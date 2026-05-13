package com.abbtech.service.impl;
import com.abbtech.dto.request.RequestItemDto;
import com.abbtech.dto.response.ResponseItemDto;
import com.abbtech.exception2.ProductErrorEnum;
import com.abbtech.exception2.ProductException;
import com.abbtech.model.Item;
import com.abbtech.repository.BrandRepository;
import com.abbtech.repository.ItemRepository;
import com.abbtech.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;

    private final BrandRepository brandRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ResponseItemDto> getAll() {

        List<Item> items = itemRepository.findAll();
        return items.stream().map(this::toResponseDto).toList();
    }

    private ResponseItemDto toResponseDto(Item item) {
        return new ResponseItemDto(
                item.getId() == null ? null : item.getId(),
                item.getName(),
                item.getPrice(),
                item.getImage(),
                item.getDescription()
        );
    }

    @Override
    public ResponseItemDto getById(Long id) {

        return itemRepository.findById(id)
                .map(this::toResponseDto)
                .orElseThrow(() -> new ProductException(
                        ProductErrorEnum.ITEM_NOT_FOUND));

    }

    @Override
    @Transactional
    public ResponseItemDto add(RequestItemDto request) {
        Item item = toItem(request);
        return toResponseDto(itemRepository.save(item));
    }

    private Item toItem(RequestItemDto request) {
        Item item = new Item();
        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setImage(request.getImage());
        item.setDescription(request.getDescription());
        return item;
    }

    @Override
    @Transactional
    public void saveAll(List<RequestItemDto> requestItems) {
        itemRepository.saveAll(requestItems
                .stream()
                .map(item -> {
                    Item newItem = new Item();
                    newItem.setActive(true);
                    newItem.setDeleted(false);
                    return newItem;
                })
                .toList());
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        itemRepository.deleteById(id);
    }

    @Override
    @Transactional
    public ResponseItemDto updateByName(String name,
                                        RequestItemDto requestItemDto) {
        Item item = itemRepository.findByName(name)
                .orElseThrow(() -> new ProductException(ProductErrorEnum.ITEM_NOT_FOUND));
        item.setName(requestItemDto.getName());
        item.setPrice(requestItemDto.getPrice());
        item.setImage(requestItemDto.getImage());
        item.setDescription(requestItemDto.getDescription());
        return toResponseDto(itemRepository.save(item));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseItemDto> getPriceRange(double min, double max) {
        return itemRepository.findByPriceBetween(min, max)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public ResponseItemDto partialUpdateByName(String name,
                                               String itemDescription) {
        Item item = itemRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException(
                        "Item not found with name: " + name));
        item.setDescription(itemDescription);
        return toResponseDto(itemRepository.save(item));
    }

    @Override
    @Transactional
    public void bulkUpdate(List<RequestItemDto> requestItems) {

        List<Item> items = requestItems.stream()
                .map(dto -> {
                    Item item = itemRepository.findById(dto.getId())
                            .orElseThrow(() ->
                                    new ProductException(ProductErrorEnum.ITEM_NOT_FOUND));

                    item.setName(dto.getName());
                    item.setPrice(dto.getPrice());
                    item.setImage(dto.getImage());
                    item.setDescription(dto.getDescription());

                    return item;
                }).toList();

        itemRepository.saveAll(items);
    }

}


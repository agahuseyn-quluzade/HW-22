package com.abbtech.service.impl;
import com.abbtech.dto.request.RequestCategoryDto;
import com.abbtech.dto.response.ResponseCategoryDto;
import com.abbtech.exception2.ProductErrorEnum;
import com.abbtech.exception2.ProductException;
import com.abbtech.model.Category;
import com.abbtech.repository.CategoryRepository;
import com.abbtech.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<ResponseCategoryDto> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    private ResponseCategoryDto toResponseDto(Category category) {
        return new ResponseCategoryDto(
                category.getId(),
                category.getName(),
                category.getDescription()

        );

    }

    @Override
    public ResponseCategoryDto getById(Long id) {
        return toResponseDto(categoryRepository.findById(id)
                .orElseThrow(() -> new ProductException(ProductErrorEnum.ITEM_NOT_FOUND)));
    }

    @Override
    @Transactional
    public ResponseCategoryDto add(RequestCategoryDto request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImage(request.getImage());  // RequestDto-da var
        category.setIsActive(true);
        category.setIsDeleted(false);
        return toResponseDto(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public ResponseCategoryDto updateById(Long id, RequestCategoryDto request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ProductException(ProductErrorEnum.ITEM_NOT_FOUND));
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImage(request.getImage());
        return toResponseDto(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void bulkUpdate(List<RequestCategoryDto> requests) {

        List<Category> categories = requests.stream()
                .map(dto -> {
                    Category category = categoryRepository.findById(dto.getId())
                            .orElseThrow(() ->
                                    new ProductException(ProductErrorEnum.ITEM_NOT_FOUND));

                    category.setName(dto.getName());
                    category.setDescription(dto.getDescription());
                    category.setImage(dto.getImage());

                    return category;
                }).toList();

        categoryRepository.saveAll(categories);
    }
}



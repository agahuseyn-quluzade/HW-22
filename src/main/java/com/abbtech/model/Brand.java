package com.abbtech.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "brand")
@Data
@NoArgsConstructor
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, unique = true, nullable = false)
    private String name;

    @Column(length = 250)
    private String description;

    @Column(length = 250)
    private String image;

    @Column(name = "is_active", nullable = false)
    @ColumnDefault("true")
    private Boolean active;

    @Column(name = "is_deleted", nullable = false)
    @ColumnDefault("false")
    private Boolean deleted;

    @Column
    @CreationTimestamp
    @ColumnDefault("CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @Column
    @UpdateTimestamp
    @ColumnDefault("CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    @OneToOne
    @JoinColumn(name = "main_category_id")
    private Category mainCategory;


    @OneToMany(mappedBy = "brand", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items;

    @ManyToMany
    @JoinTable(name = "item"
            , joinColumns = @JoinColumn(name = "brand_id", table = "brand", foreignKey = @ForeignKey(name = "fk_brand_category"))
            , inverseJoinColumns = @JoinColumn(name = "category_id", table = "category", foreignKey = @ForeignKey(name = "fk_category_brand")))
    private List<Category> categories;

}
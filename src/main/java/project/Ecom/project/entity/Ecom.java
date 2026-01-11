package project.Ecom.project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Data
@NoArgsConstructor
@Table(name="product")
public class Ecom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @NotNull
    private String brand;

    private String buiyerName;
    private String sellerName;

    @NotNull
    private Integer price;

    private Double ratings = 0.0;
    private String description;
    private String category;
    private String quality;

    @OneToMany(mappedBy = "ecom", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EcomReview> reviews;

    @OneToMany(mappedBy = "ecom", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EcomImg> images;

    public Ecom(Long id,
                String name,
                String brand,
                String buiyerName,
                String sellerName,
                Integer price,
                Double ratings,
                String description,
                String category,
                String quality,
                List<String> imageFiles,
                List<EcomReview> reviews) {

        this.id = id;
        this.name = name;
        this.brand = brand;
        this.buiyerName = buiyerName;
        this.sellerName = sellerName;
        this.price = price;
        this.ratings = ratings;
        this.description = description;
        this.category = category;
        this.quality = quality;
        this.reviews = reviews;

        this.images = imageFiles.stream()
                .map(file -> new EcomImg(file, this))
                .toList();
    }
}

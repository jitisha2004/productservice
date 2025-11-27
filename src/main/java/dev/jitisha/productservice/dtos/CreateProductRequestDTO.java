package dev.jitisha.productservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequestDTO {
    private long id;
    private String title;
    private String description;
    private double price;
    private String imageUrl;
    private String category;
}

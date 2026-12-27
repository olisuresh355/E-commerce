package com.suresh.ecom.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private int price;
    private String description;
    private boolean productAvailable;
    private int stockQuantity;
    private String brand;
    private String category;
    private Date releaseDate;

    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;
}

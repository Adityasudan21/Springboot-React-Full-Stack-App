package com.ecom.Backend.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String category;
    private String name;
    private String brand;
    private String description;
    private boolean productAvailable;
    private BigDecimal price;
    private int stockQuantity;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseDate;
    private String imageName;
    private String imageType;
    @Lob // Lob stands for Large Binary Object
    private byte[] imageData;


}

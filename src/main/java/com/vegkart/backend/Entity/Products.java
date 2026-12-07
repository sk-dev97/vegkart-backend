
package com.vegkart.backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;

    @Column(length = 2000)
    private String description;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private String unit;

    private Integer stock;

    // Kept for compatibility with existing product records.
    private String imageUrl;

    private String sku;

    @Column(precision = 5, scale = 2)
    private BigDecimal discount;

    private boolean featured;

    // Image 1
    private String image1Name;
    private String image1Type;

    @JsonIgnore
    @Lob
    @Column(name = "image1_data", columnDefinition = "MEDIUMBLOB")
    private byte[] image1Data;

    // Image 2
    private String image2Name;
    private String image2Type;

    @JsonIgnore
    @Lob
    @Column(name = "image2_data", columnDefinition = "MEDIUMBLOB")
    private byte[] image2Data;

    // Image 3
    private String image3Name;
    private String image3Type;

    @JsonIgnore
    @Lob
    @Column(name = "image3_data", columnDefinition = "MEDIUMBLOB")
    private byte[] image3Data;

    // Image 4
    private String image4Name;
    private String image4Type;

    @JsonIgnore
    @Lob
    @Column(name = "image4_data", columnDefinition = "MEDIUMBLOB")
    private byte[] image4Data;
}

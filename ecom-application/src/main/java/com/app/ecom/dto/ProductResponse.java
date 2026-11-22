package com.app.ecom.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

//@Data
//public class ProductResponse {
//    private Long id;
//    private String name;
//    private String description;
//    private BigDecimal price;
//    private Integer stockQuantity;
//    private String category;
//    private String imageUrl;
//    private Boolean active;
//}


public record ProductResponse(Long id,
         String name,
         String description,
        BigDecimal price,
        Integer stockQuantity,
         String category,
         String imageUrl,
         Boolean active){


}

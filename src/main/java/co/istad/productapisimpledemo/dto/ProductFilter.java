package co.istad.productapisimpledemo.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductFilter {
    private String name;
    private String code;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Boolean isAvailable;
    private Integer categoryId;

//    many to many
    private List<String> tagNames;
}

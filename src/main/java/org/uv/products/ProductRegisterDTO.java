package org.uv.products;

import lombok.Data;

@Data
public class ProductRegisterDTO {
    private String name;
    private String description;
    private Double price;
}

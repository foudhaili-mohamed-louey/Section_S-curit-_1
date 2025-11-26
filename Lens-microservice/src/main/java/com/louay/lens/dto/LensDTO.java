package com.louay.lens.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LensDTO {

    private Long id;
    private String name;
    private String type;

    private String model;
    private String brand;
}

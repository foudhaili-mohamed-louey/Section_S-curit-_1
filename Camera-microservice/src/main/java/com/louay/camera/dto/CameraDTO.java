package com.louay.camera.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CameraDTO {
    private Long id;
    private String brand;
    private String model;
}

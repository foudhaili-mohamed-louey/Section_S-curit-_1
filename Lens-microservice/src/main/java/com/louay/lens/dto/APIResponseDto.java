package com.louay.lens.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {

    private CameraDTO cameraDTO;
    private LensDTO lensDTO;

}

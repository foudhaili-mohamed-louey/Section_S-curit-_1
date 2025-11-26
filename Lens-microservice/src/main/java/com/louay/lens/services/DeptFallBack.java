package com.louay.lens.services;

import com.louay.lens.dto.CameraDTO;
import org.springframework.stereotype.Component;

@Component
public class DeptFallBack implements APIClient {


    @Override
    public CameraDTO getCameraByModel(String cameraModel) {
        return null;
    }
}
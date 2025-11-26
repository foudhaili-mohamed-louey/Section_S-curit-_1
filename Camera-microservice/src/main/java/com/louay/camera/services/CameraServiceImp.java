package com.louay.camera.services;

import com.louay.camera.repos.CameraRepository;
import lombok.AllArgsConstructor;
import com.louay.camera.dto.CameraDTO;
import com.louay.camera.entities.Camera;
import org.springframework.stereotype.Service;


@AllArgsConstructor
@Service
public class CameraServiceImp implements CameraService {


    private CameraRepository cameraRepository;

    @Override
    public CameraDTO getCameraByModel(String model){
        Camera camera = cameraRepository.findByModel(model);
        return new CameraDTO(
                camera.getId(),
                camera.getBrand(),
                camera.getModel()
        );
    }
}

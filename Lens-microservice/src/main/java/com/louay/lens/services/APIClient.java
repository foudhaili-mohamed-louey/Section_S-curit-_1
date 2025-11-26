package com.louay.lens.services;

import com.louay.lens.dto.CameraDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:9090", value = "CAMERA-MICROSERVICE")
//@FeignClient(name = "CAMERA",fallback = DeptFallBack.class)
@FeignClient(name = "CAMERA")
public interface APIClient {
    @GetMapping("api/cameras/{camera-model}")
    CameraDTO getCameraByModel(@PathVariable("camera-model")
                               String cameraModel
    );
}

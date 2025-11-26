package com.louay.camera.repos;

import com.louay.camera.entities.Camera;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CameraRepository extends JpaRepository<Camera, Long> {
    Camera findByModel(String model);
}

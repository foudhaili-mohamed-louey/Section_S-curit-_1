package com.louay.camera;

import com.louay.camera.entities.Camera;
import com.louay.camera.repos.CameraRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CameraMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CameraMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CameraRepository cameraRepository) {
        return args -> {
            cameraRepository.save(Camera.builder()
                    .brand("Nikon")
                    .model("z6")
                    .build());
            cameraRepository.save(Camera.builder()
                    .brand("Sony")
                    .model("Alpha 7")
                    .build());

        };
    }
}

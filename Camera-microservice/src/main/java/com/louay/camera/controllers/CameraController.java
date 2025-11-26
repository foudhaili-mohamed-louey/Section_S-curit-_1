package com.louay.camera.controllers;

import com.louay.camera.config.Configuration;
import com.louay.camera.dto.CameraDTO;
import com.louay.camera.repos.CameraRepository;
import com.louay.camera.services.CameraService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cameras")

public class CameraController {
    private CameraService cameraService;
       @Value("${build.version}")
       private String buildVersion;



        @Autowired
       Configuration configuration;

        public CameraController(CameraService cameraService){
            this.cameraService = cameraService;
        }

    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }



        @GetMapping("{model}")
        public ResponseEntity<CameraDTO> getCameraByModel(@PathVariable("model")
                                                         String model )
        {
            return new ResponseEntity<CameraDTO>(
                    cameraService.getCameraByModel(model), HttpStatus.OK);
        }

    @GetMapping("/version")
    public ResponseEntity<String> version()
    {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }


}

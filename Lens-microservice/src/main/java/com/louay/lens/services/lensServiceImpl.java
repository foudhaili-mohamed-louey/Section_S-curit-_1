package com.louay.lens.services;

import com.louay.lens.dto.APIResponseDto;
import com.louay.lens.dto.CameraDTO;
import com.louay.lens.dto.LensDTO;
import com.louay.lens.entities.Lens;
import com.louay.lens.repos.LensRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@AllArgsConstructor
public class lensServiceImpl implements lensService {

    private LensRepository lensRepository;
    //private WebClient webClient;
    private APIClient apiClient;

    @Override
    public APIResponseDto getLensById(Long id) {
        Lens lens = lensRepository.findById(id).get();

        /*CameraDTO cameraDTO = webClient.get()
                .uri("http://localhost:9090/api/cameras/" +
                        lens.getModel())
                .retrieve()
                .bodyToMono(CameraDTO.class)
                .block();*/

        CameraDTO cameraDTO = apiClient.getCameraByModel(lens.getModel());


        String Dname;

        if (cameraDTO == null) {
            Dname = "Undefined";
        } else {
            Dname = cameraDTO.getBrand();
        }

        LensDTO lensDTO = new LensDTO(
                lens.getId(),
                lens.getName(),
                lens.getType(),
                lens.getModel(),
                Dname
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setLensDTO(lensDTO);
        apiResponseDto.setCameraDTO(cameraDTO);

        return apiResponseDto;
    }
}

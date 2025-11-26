package com.louay.lens.services;

import com.louay.lens.dto.APIResponseDto;
import com.louay.lens.dto.LensDTO;

public interface lensService {
    APIResponseDto getLensById(Long id);

}

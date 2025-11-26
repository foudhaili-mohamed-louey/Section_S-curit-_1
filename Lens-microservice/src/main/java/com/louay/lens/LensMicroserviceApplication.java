package com.louay.lens;

import com.louay.lens.config.Configuration;
import com.louay.lens.entities.Lens;
import com.louay.lens.repos.LensRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
@EnableConfigurationProperties(Configuration.class)
public class LensMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(LensMicroserviceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(LensRepository lensRepository) {
        return args -> {
            lensRepository.save(Lens.builder()
                    .type("Prime Lens")
                    .name("Canon EF 50mm f/1.8 STM")
                    .model("z6")
                    .build());

            lensRepository.save(Lens.builder()
                    .type("Zoom Lens")
                    .name("Nikon AF-S 24-70mm f/2.8E ED VR")
                    .model("z6")
                    .build());

            lensRepository.save(Lens.builder()
                    .type("Wide-Angle Lens")
                    .name("Sony FE 16-35mm f/2.8 GM")
                    .model("Alpha 7")
                    .build());

            lensRepository.save(Lens.builder()
                    .type("Telephoto Lens")
                    .name("Sigma 150-600mm f/5-6.3 DG OS HSM")
                    .model("Alpha 7")
                    .build());

        };
    }

    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}

package com.neosoft.order_service.config;

import com.neosoft.order_service.client.CustomeErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    ErrorDecoder errorDecoder(){
        return new CustomeErrorDecoder();
    }
}

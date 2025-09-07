
        package com.ra.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    private static final String CLOUD_NAME = "thanhkiet";
    private static final String API_KEY = "277173437791653";
    private static final String API_SECRET = "ppvq21j54_Jpfltr4b-DS58-";

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("cloud_name", CLOUD_NAME,
                "api_key", API_KEY, "api_secret", API_SECRET));
    }
}


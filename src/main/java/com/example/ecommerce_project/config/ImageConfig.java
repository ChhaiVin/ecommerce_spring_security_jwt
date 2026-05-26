package com.example.ecommerce_project.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Configuration
public class ImageConfig implements WebMvcConfigurer {
    @Value("${spring.upload-dir}")
    private String uploadDir;

    public String saveImage(MultipartFile file){
        if(file == null || file.isEmpty()){
            return null;
        }
        try{
            // Create Folder if not
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();

            if(Files.notExists(uploadPath)){
                Files.createDirectories(uploadPath);
            }

            String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
            String extension ="";

            int dotIndex = originalFilename.lastIndexOf('.');
            if(dotIndex != -1){
                extension = originalFilename.substring(dotIndex);
            }

            // Create fileName new by not duplicate name
            String fileName = UUID.randomUUID() + extension;


            Path filePath = uploadPath.resolve(fileName);

            // Save to database
            file.transferTo(filePath.toFile());

            return "uploads/" + fileName;

        }catch (IOException e){

            throw new RuntimeException("Could not save image",e);
        }
    }

    //    method for show to Clients
    public void addResourceHandlers(ResourceHandlerRegistry registry){
        Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:"+uploadPath+"/");
    }

}

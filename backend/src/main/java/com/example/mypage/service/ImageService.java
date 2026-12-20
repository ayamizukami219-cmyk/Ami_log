package com.example.mypage.service;

import org.springframework.stereotype.Service;


import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class ImageService {
    private final Path uploadDir = Paths.get("uploads");

}




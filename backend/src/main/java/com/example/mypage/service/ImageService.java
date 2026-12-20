package com.example.mypage.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ImageService {
    private final Path uploadDir = Paths.get("uploads");
    private void createUploadDirectory() throws IOException {
        Files.createDirectories(uploadDir);
    }
    public String saveImage(MultipartFile file) throws IOException {

        // ファイルが選択されていない場合はエラーにする
        if (file.isEmpty()) {
            throw new IllegalArgumentException("画像ファイルが選択されていません");
        }
        // ファイル名が取得できない場合はエラーにする
        String originalFilename = file.getOriginalFilename();

        if (originalFilename == null || !originalFilename.contains(".")) {
            throw new IllegalArgumentException("ファイル名が正しくありません");
        }
        // 保存先フォルダを作成する
        createUploadDirectory();
        // ファイル名が重複しないようにランダムな名前を作る
        String fileName = UUID.randomUUID() + getExtension(originalFilename);


        return null;
    }
    private String getExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf("."));
    }
}




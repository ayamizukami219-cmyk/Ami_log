package com.example.mypage.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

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
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "画像ファイルが選択されていません"
            );
        }
        // 許可する画像形式
        String contentType = file.getContentType();
        if (!"image/jpeg".equals(contentType)
                && !"image/png".equals(contentType)
                && !"image/webp".equals(contentType)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "JPEG・PNG・WebP形式の画像を選択してください"
            );

        }

        // ファイル名が取得できない場合はエラーにする
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.contains(".")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "ファイル名が正しくありません"
            );
        }

        // 許可する拡張子
        String extension = getExtension(originalFilename);
        if (!extension.equalsIgnoreCase(".jpg")
                && !extension.equalsIgnoreCase(".jpeg")
                && !extension.equalsIgnoreCase(".png")
                && !extension.equalsIgnoreCase(".webp")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "対応していない画像形式です"
            );
        }

        // 保存先フォルダを作成する
        createUploadDirectory();

        // ファイル名が重複しないようにランダムな名前を作る
        String fileName = UUID.randomUUID() + extension;

        // 保存先とファイル名を組み合わせる
        Path filePath = uploadDir.resolve(fileName);

        // 画像ファイルを保存する
        Files.copy(file.getInputStream(), filePath);

        // ブラウザから画像を表示するためのパスを返す
        return "/uploads/" + fileName;
    }
    private String getExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf("."));
    }
}




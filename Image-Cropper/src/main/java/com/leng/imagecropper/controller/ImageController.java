package com.leng.imagecropper.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("api")
public class ImageController {



    @GetMapping("check")
    public ResponseEntity<String> check() {
        return ResponseEntity.ok().body("Hello World");
    }
    @PostMapping("upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok().body("Uploaded Successfully");
    }
}

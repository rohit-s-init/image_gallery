package com.example.mygallery.controller;

import java.io.IOException;
import java.util.Base64;

// import org.apache.logging.log4j.util.Base64Util;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;

@Controller
public class Home {

    @GetMapping("/home")
    public String home() {
        return "Index.html";
    }

    @GetMapping("/upload")
    public String upload() {
        return "Upload.html";
    }



}

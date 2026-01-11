package com.REST.controller;

import com.REST.dto.teacherdto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TeacherController {

    @GetMapping("/teacher")
    public teacherdto getteacher(){
        return new teacherdto("deepesh soni",83289539,33,"deepesh.soni@gmail.com");
    }
}

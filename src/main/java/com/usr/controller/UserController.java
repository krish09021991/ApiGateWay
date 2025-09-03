package com.usr.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/public/getPublic")
    public String getAll() {
        logger.info("get Public ");
        return "String Public URL";
    }

    @GetMapping("/public/getAll")
    public String getAdmin() {
        return "String Public Admin";
    }
}

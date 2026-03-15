package com.example.employeecrudexample.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestDBController {

    @Autowired
    private MongoTemplate mongoTemplate;


    @GetMapping
    public String getDBConnection(){
        try {
            String dbName = mongoTemplate.getDb().getName();
            return "Successfully Connected: "+dbName;
        }catch(Exception ex){
            return "Unable to connect"+ex.getMessage();

        }

    }
}

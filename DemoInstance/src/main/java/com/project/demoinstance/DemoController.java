package com.project.demoinstance;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class DemoController {
//    @Value("${server.port}")
//    private String port;

    @GetMapping("testGetEndpoint")
    public String testGetEndpoint(){
//        System.out.println("port: " + port);
        return "Test Get Executed Successfully";
    }
}

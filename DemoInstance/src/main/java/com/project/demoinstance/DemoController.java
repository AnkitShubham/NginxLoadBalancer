package com.project.demoinstance;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class DemoController {

    @GetMapping("testGetEndpoint")
    public String testGetEndpoint(){
        return "Test Get Executed Successfully";
    }
}

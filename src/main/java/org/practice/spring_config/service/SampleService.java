package org.practice.spring_config.service;

import org.springframework.stereotype.Service;

@Service
public class SampleService {
    public void printMessage(){
        System.out.println("Sample service");
    }

}

package com.ingedwin.springboot.aop.springboot_aop.services;

import org.springframework.stereotype.Service;

import com.ingedwin.springboot.aop.springboot_aop.interfaces.GreetingService;

@Service
public class GreetingServiceImpl implements GreetingService{

    @Override
    public String sayHello(String person, String phrase) {
        String greeting = phrase + " " + person;
        System.out.println(greeting);
        return greeting;
    }

}

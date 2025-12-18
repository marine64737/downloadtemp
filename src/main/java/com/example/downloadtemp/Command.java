package com.example.downloadtemp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.List;

@Component
public class Command implements CommandLineRunner {
    @Autowired
    WebClientServiceImpl webClientService;

    @Override
    public void run(String... args) throws Exception {
//        StringBuilder sb = new StringBuilder();
//        List<Problem> tmp = webClientService.get(0);
//        Field[] list = tmp.get(0).getClass().getDeclaredFields();
//        for (Field f : list){
//            sb.append(f);
//            sb.append('\n');
//        }
//        System.out.println(sb);
    }
}

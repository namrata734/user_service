package com.example.UserService.Strategy;

import java.util.List;

public class Singleton {
    private static List<Singleton> instances;

    private Singleton(){

    }
    private static int i = -1;
    public static Singleton getInstances() {
        if(i < 5){
            instances.add(new Singleton());
        }
        i++;
        return instances.get(i%5);
    }
}

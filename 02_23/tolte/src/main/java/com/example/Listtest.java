package com.example;
import java.util.ArrayList;
import java.util.List;


public class Listtest {
    public static void task01(){
        List<String> names = new ArrayList<>(); 
        names.add("Zoli");
        names.add("Józsi");
        names.add("Marci");
        System.out.println(names.get(0));
        System.out.println(names.size());
    }
}

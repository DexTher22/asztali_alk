package com.example;

public class Solution2 {
    public static void task01(){
        Employee[] empArray = new Employee[3];
        Employee zoli = new Employee();
        zoli.name = "Zoli";
        zoli.city = "Szeged";
        zoli.salary = 10000;
        empArray[0] = zoli;

        Employee jozsi = new Employee();
        jozsi.name = "Józsi";
        jozsi.salary = 110000;
        empArray[1] = jozsi;

        Employee marci = new Employee();
        marci.name = "Marci";
        marci.salary = 120000;
        empArray[2] = marci;

        System.out.println(empArray[0].city);
    }
}

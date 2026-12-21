package com.basics;

public class P14BasicProgram9 {
    static int a;
    static{
        System.out.println("good morning");
    }
    public static void main(String[] args){
        System.out.println("main method started");
        System.out.println(a);   //0
        System.out.println("main method ended");
    }

}

/*
here the intializer part is intializing the default values for ourdata
default value for int is zero and for string it is null
 */
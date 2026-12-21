package com.staticvsinstance;

public class P09 {
    static{
        System.out.println("hi"); // static block
    }

    static void main() {
        System.out.println("main method started");
        System.out.println("main method ended");
    }

    static{
        System.out.println("hello");   // static block
    }
    {
        System.out.println("namasthey");     // instance block
    }
}
/*
here the instance block is not executed because of we are not created objject for executing the instance blocks

 */
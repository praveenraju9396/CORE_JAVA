package com.staticvsinstance;

public class P10 {
    static{
        System.out.println("hi"); // static block
    }

    static void main() {
        System.out.println("main method started");
        P10 obj = new P10();   // whenever javac executec this loine then automatically instance blocks are executed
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
output
------------

hi
hello
main method started
namasthey
main method ended


 */
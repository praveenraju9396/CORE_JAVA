package com.staticvsinstance;

public class P13 {
    static P13 obj = new P13(); // here we put static for object reference variable

    static{
        System.out.println("static block1");
    }
    {
        System.out.println("instance method1");
    }

    static void main() {
        System.out.println("main method started");
        System.out.println("main method ended");
    }
    static{
        System.out.println("static block2");
    }
}

/*
whenever we have static variable and static block then jvm will execute first static variable then only it looks for static blocks.
 */



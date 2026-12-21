package com.staticvsinstance;

public class P11 {
    static{
        System.out.println("static method1");
        P11 obj = new P11();  // yes,its possible to create object at this place and also methods,blocks,constructors
//        whenever javac executes above object then automatically instance blocks ar executed
    }
    {
        System.out.println("instance method1");
    }

    static void main() {
        System.out.println("main method started");
        System.out.println("main method ended");
    }
    {
        System.out.println("instance method2");
    }
    static{
        System.out.println("static method2");
    }
}

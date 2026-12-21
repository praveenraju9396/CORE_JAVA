package com.staticvsinstance;

public class P12 {
    P12 obj = new P12();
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
here the instance block is not executed because of entire object is declared with help of object reference variable
it is not a static so thats why instance block is not executed
 */

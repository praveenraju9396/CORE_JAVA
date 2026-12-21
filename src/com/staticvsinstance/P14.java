package com.staticvsinstance;

public class P14 {
    static{
        System.out.println("static block 1 ");
        System.out.println("static block 2 ");
    }
    {
        System.out.println("instance block1");
        System.out.println("instance block 2 ");
    }

    static void main() {
        System.out.println("main method started");
        P14 obj = new P14();
        P14 obj1= new P14();
        System.out.println("main method ended");
    }
}

/*
static blocks loads whenever the class loads
instance block loads whenever the object is created
for every object the instance block is going to load
in this proram we are created two objewcts thats why instance block is executed two times
 */
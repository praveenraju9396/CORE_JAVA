package com.staticvsinstance;
//from this program onwrds we are going to discuss about static blocks vs instance blocks
//in java blocks will execute automatically we no need to call explicitly
// instance block loads whenever the object is created
public class P08 {
    static void main() {
        System.out.println("main method started");
        System.out.println("main method ended");

    }
    static{
        System.out.println("hi,hello,how are you");
    }
}


/*
hi,hello,how are you
main method started
main method ended

here prepare is helping to prepare the static blocks and static variables before main method ,whenever the class loads

 */
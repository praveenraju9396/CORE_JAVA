package com.basics;

public class P13BasicProgram8 {
    static{
        System.out.println("good morning");
    }

    static void main() {
        System.out.println("main method started");
        System.out.println("main method ended");
    }
    static{
        System.out.println("good day ");
    }
}

/*
here th output be like

good morning
good day
main method started
main method ended

because of prepare .prepare is helping to prepare the static blocks and static variables before main method whenever the class loads
in every program we no need to call for blocks but we need to call for methods
 */
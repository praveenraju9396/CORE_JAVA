package com.staticvsinstance;
//from P07 onwards we are going to discuss about static methods and instance methods
public class P07 {
    public static void hello() {// it ios not a block it is a static method
        hello1(); // not only a main method static method can call in another static method also
        System.out.println("good morning");
    }

    public static void main(String[] args) {          // main method
        System.out.println("main method started");
        hello();  // static method can call directly in a static area
        welcome(); //          """
        P07 obj = new P07();
        obj.namasthey();// acees instance method in static area with help of object
        obj.hello3(); // static methods can call with help of object but it gives warning
        P07.hello4();   // static methods can call with help of class name
        System.out.println("main method ended");
    }

    public static void welcome(){           // static method
        System.out.println("welcome to java static vs instance methods ");
    }

    void namasthey(){// instance method

        System.out.println("namasthey ");
    }

    static void hello1(){
        System.out.println("hello1 msg");

    }

    static void hello2(){
        System.out.println("hello2 msg");
    }
    void namasthey1(){
        hello2(); // not only in main method and static methods static methods can call directly in instance methods also
        System.out.println("amasthey1 msg");


    }
    static void hello3(){
        System.out.println("hello3 msg");
    }
    static void hello4(){
        System.out.println("hello 4");
    }
    void namasthey2(){
        System.out.println("namasthey 2 msg ");
    }
    void namasthey3(){
        System.out.println("namasthey3 msg");
    }
    void namasthey4(){
//        obj.namasthey3();  instance method cannot call with object in another instance method
        namasthey2(); //one instance method can call directly in another instance method
    }
}

/*
in static methods we can call static methods directly or with help of class name  or with help of object also
we need to create an object to call instance methods in stack area
in instance methods we can call instance methods directly
in instance methods we can call static methods also not a problem

OUTPUT:-
--------------
main method started
hello1 msg
good morning
welcome to java static vs instance methods
namasthey
hello3 msg
hello 4
main method ended

 */

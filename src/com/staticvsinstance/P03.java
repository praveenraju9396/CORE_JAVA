package com.staticvsinstance;
/* variables are classified into three types
            static variable(it is usefull for the data is same for all objects)
            local variable(whenever we dont want to use variables outside of methods we use local variables)
            instance variable(it is useful for changing the data from object to object)

in class, we can write static ad instance variables only.local variables we can write in inside of methods
 */
public class P03 {
    static String orgName="vcube";   // static variable
    static int orgId=555;

    int sid;                        // instance variable
    String sname;


    static void main() {
        System.out.println("main method started");
        System.out.println(orgId);
        System.out.println(orgName);  // accessisng static variable  data directly in static method

        P03 student1 = new P03();  // creating an object for accessing instance data in static method
        student1.sid=1;
        student1.sname="praveen";
        System.out.println("the first joining student id is "+student1.sid);
        System.out.println("the first joining student name is "+student1.sname);

        System.out.println(P03.orgName);
        System.out.println(P03.orgId);  // static data can call with help of classname


        int a =10;     // local variables
        int b=20;
        int c=(a+b);
        System.out.println("sum of " + a + " and " + b + " is: " +(c));
    }

}

/*
static data can call directly or with help of class name also but the recommended approach is with help of class name.

 */
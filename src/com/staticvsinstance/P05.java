package com.staticvsinstance;
//why static data can call with class name
public class P05 {
    static int orgId=555;
    static String orgName="vcube";

    static void main() {
        System.out.println("main method started");
        int orgId=666;           // both static variables and local variables have same variable names
        String orgName="vss";

        System.out.println(orgId);
        System.out.println(orgName);  // static data can call directly so priority goes to local variable

        System.out.println(P05.orgId);
        System.out.println(P05.orgName); //here we are calling with class name so class variables data is accessed
        System.out.println("main method ended");
    }
}

/*
whenever we have local variables and static variables have same variable names
if we are going to access directly the priority is going to local variables
if we want to access class variables we must need to call by using classname
 */
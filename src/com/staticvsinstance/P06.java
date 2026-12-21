package com.staticvsinstance;
// can we call static data with object reference variable?
public class P06 {
    static int id=1;
    static String name="IT";

    static void main() {
        P06 obj = new P06();
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}
/*
finally the beauty of static is :- the static data we can access by using
                                        .class name(recommended approach)
                                        .directly(not recommended)
                                        .object reference variable (gives warning not error)

but whenever we have same data within the method the priority goes to local variable not class variable.

 */
package com.staticvsinstance;
//default values for static ,local,instance variables?
public class P04 {
    static int id;
    static String name;
    int id1;
    String name1;

    static void main() {

        P04 obj = new P04();


        System.out.println(id); //0
        System.out.println(name); //null


        System.out.println(obj.id1); //0
        System.out.println(obj.name1); // null


        int a1;
        String s1;
//        System.out.println(a1);
//        System.out.println(s1);    i.e., for local variables jvm will not provide any default values

        /*
for local variables jvm will not provide any default values.so whenever we try to access local variables
without intializing we wii get compile time error like local variable a1,s1 may not have been intialized.
 */

        int a2=10;
        String s2="nani";
        System.out.println(a2);
        System.out.println(s2);

//        static int a3=20;  it is not possible to put static for local variables
//        not only static public private protect also not valid
//        the valid keyword which is acceptable by the local variable is final only


        final int x=100;
        System.out.println(x); //100
    }

}

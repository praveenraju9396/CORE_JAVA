package com.basics;

public class P08BasicProgram6 {
    static void main() {
        System.out.println("hi");
        System.out.println("hello");
//        System.out.println(hi);           -->string must and should enclosed within a double quotes
        System.out.println('a');
//        System.out.println('hi');         -->in single quotes we can give only one character
//        System.out.println('namasthey');  -->in single quotes we can give only one character
        System.out.println(100);
        System.out.println(100.00);
//        System.out.println("hi","hello"); ->concatenation (+) is not used
        System.out.println("hi,hello");
//        System.out.println("hi",100);     ->concatenation (+) is not used
        System.out.println("hi"+100);
        System.out.println("hi"+'a');
        System.out.println(1+2+3);
        System.out.println("1"+"2"+"3");
//        System.out.println(8463997277);   ------> for storing big numbers we need to use L or l (Or) in string
        System.out.println(8463997277L);
        System.out.println("8463997277");


        System.out.println(8675665848496148496666666666.221411111111111111115);
        System.out.println(8675665848496148496666666666.221411111111111111115f);

//        In Java, whole numbers default to int (which maxes out around 2.14 billion),
//        while decimal numbers default to double (which handles massive numbers up to 1.8 × 10³⁰⁸ using scientific notation).


    }
}

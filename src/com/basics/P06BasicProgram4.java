package com.basics;

public class P06BasicProgram4 {
    static void main() {
        System.out.println("HI");
    }
}

//public class B{                            -->HERE WE GET ERROR WHEN WE DO UNCOMMENT
//    static void main() {
//        System.out.println("HELLO");
//    }
//}

class B{
    static void main() {
        System.out.println("HELLO");
    }

}

class C{
    void Main(){                  // compiled but not executed (main is differed from Main)
        System.out.println("NAMASTHEY");
    }

}


/*
CAN WE HAVE N NO.OF PUBLIC CLASSES IN A SINGLE PROGRAM? ------>NO ERROR OCCURRED
CAN WE HAVE N NO.OF CLASSES IN A SINGLE PROGRAM?-----------> YES

IS CLASS NAME STARTS WITH CAPITAL LETTER ONLY?-------->YES
WHAT HAPPENS IF WE DON'T USE A CLASS NAME STARTS WITH CAPITAL LETTER? -------> YOU SHOULD NOT FOLLOW CODING ETHICS

WHAT HAPPENS WHEN WE USE MAIN METHOD FOR EACH AND EVERY CLASS? --------> WE DO EXECUTE FOR EACH AND EVERY METHOD IN INTELLIJ
BUT RECOMMENDED APPROACH IS WRITING A SINGLE PUBLIC CLASS WITHIN THE SAME FILENAME.


FROM JAVA25 ONWARDS THE MAIN METHOD CAN BE DECLARED AS
                  void main(){
                  }

CAN WE CHANGE MAIN METHOD NAME?--------->NO
WHAT HAPPENS?--->COMPILED BUT NOT EXECUTED

VOID MEANS NOTHING SO IT CANNOT RETURN ANYTHING

 */

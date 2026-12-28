package basicPrograms;

public class typeconversion
{
    static void main() {
//        1.Implicit/Automatic/Widening:Compiler
//        Low Datatype to High Datatype
//        byte-short-char-int-long-float-double

//        short a=225;  //2kg
//        int b=a;      //5kg  byte->int
        //byte b=a;  //127

//        int a=22;
//        float b=a;
       // char a='D'; //Alphabet
        //int b=a; //Number
       // float b=a;
//        2.Explicit/Manual/Narrowing:Developer/SDET
//        High Datatype to Low Datatype
//        double-float-long-int-char-short-byte

//        float a=22.33f;
//        int b=(int)a;

        //float a=35.55f;
        int a=35;
        char b=(char)a;

        System.out.println(a); //22  22.33  33.55
        System.out.println(b); //22.0 68.0  22 #

    }
}

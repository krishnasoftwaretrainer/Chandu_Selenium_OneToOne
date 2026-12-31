package operators;

import java.util.Scanner;

public class Arthametic
{
    static void main() {

        Scanner scan=new Scanner(System.in);
       // int a=5,b=2;
        System.out.println("Enter any two values:");
        int a=scan.nextInt();
        int b=scan.nextInt();
        System.out.println(a+b); //7
        System.out.println(a-b); //3
        System.out.println(a*b); //10
        System.out.println(a/b); //2
        System.out.println(a%b); //1
    }
}

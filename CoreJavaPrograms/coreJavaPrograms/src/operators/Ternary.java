package operators;

import java.util.Scanner;

public class Ternary
{
    static void main() {
       // int obtainedmarks=25; //>=35
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Student Marks:");
        int obtainedmarks=scan.nextInt();
        //boolean result=obtainedmarks>=35?true:false;
        String result=obtainedmarks>=35?"Pass":"Fail";

        System.out.println("Result:"+result);
    }
}

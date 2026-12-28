package basicPrograms;
import java.util.Scanner;

public class ScannerMethods  //User define Class
{
    static void main()
    {
        Scanner scan=new Scanner(System.in); //Pre-define Class:Object Creation
        //byte a=scan.nextByte();
        //short a=scan.nextShort();
        //int a=scan.nextInt();
        //long a=scan.nextLong();
       // float a=scan.nextFloat();
        //double a=scan.nextDouble();
        //boolean a=scan.nextBoolean();
        //String a=scan.next();
        //String a=scan.nextLine();
        char a=scan.next().charAt(4);
        System.out.print(a);

    }
}

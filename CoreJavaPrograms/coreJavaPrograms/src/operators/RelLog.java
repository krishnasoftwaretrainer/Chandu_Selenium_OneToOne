package operators;

public class RelLog
{
    static void main() {
        int a=10,b=20,c=30,d=40;

        System.out.println((a>b)&&(c<d)); //false
        System.out.println((a>b)||(c<d)); //true

        System.out.println((a<=b)&&(c>=d)); //false
        System.out.println((a<=b)||(c>=d)); //true
    }
}

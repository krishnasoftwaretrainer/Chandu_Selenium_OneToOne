package operators;

public class Relational
{
    static void main() {

        float a=5.5f;
        float b=5.5f;

        System.out.println(a<b);  //true false
        System.out.println(a<=b); //true true

        System.out.println(a>b); //false false
        System.out.println(a>=b); //false true

        System.out.println(a==b); //false true
        System.out.println(a!=b); //true  false

    }
}

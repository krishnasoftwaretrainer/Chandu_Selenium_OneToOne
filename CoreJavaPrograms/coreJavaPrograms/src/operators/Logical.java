package operators;

public class Logical
{
    static void main() {

        boolean a=true;
                a=false;
        boolean b=true;
                b=false;  //Normal Variable

        System.out.println(a&&b); //true false false false
        System.out.println(a||b); //true true  true false

        System.out.println(!a); //false false true  true

        System.out.println(!(a&&b)); //false true true true
        System.out.println(!(a||b)); //false false false true

    }
}

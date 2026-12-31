package basicPrograms;

public class ScopeOfVariables
{
    static int a=10; //Global -->Static
    int b=20; //Global -->Non-Static or Instance

    static void main()
    {
        int c=30; //Local Variable
        final int d=40;
        ScopeOfVariables scope=new ScopeOfVariables();
        System.out.println("a:"+ScopeOfVariables.a); //Class reference
        System.out.println("b:"+scope.b);
        System.out.println("c:"+c);
       // d=50;
        System.out.println("d:"+d);

    }
}




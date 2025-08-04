package Chapter1.Polymorphism;

public class CompileTimePolymorphism {

    public int add(int a, int b)
    {
        return a + b ;
    }

    public int add(int a, int b, int c)
    {
        return a+b+c;
    }

    public int add(int ...a)
    {
        int sum = 0;
        for(int i : a){
            sum += i;
        }
        return sum;
    }
}

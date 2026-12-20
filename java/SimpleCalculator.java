class SimpleCalculator
{
    static void add(int a,int b)
    {
        System.out.println(a+b);
    }
    static void sub(int a,int b)
    {
        System.out.println(a-b);
    }
    static void mul(int a,int b)
    {
        System.out.println(a*b);
    }
    static void div(int a,int b)
    {
        if(b!=0)
            System.out.println((double)a/b);
        else
            System.out.println("Cannot divide by zero");
    }
    public static void main(String[] args)
    {
        add(10,5);
        sub(10,5);
        mul(10,5);
        div(10,5);
    }
}

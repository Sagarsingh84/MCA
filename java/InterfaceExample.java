interface Operation
{
    void calculate(int a,int b);
}
class InterfaceExample implements Operation
{
    public void calculate(int a,int b)
    {
        System.out.println(a+b);
    }
    public static void main(String[] args)
    {
        InterfaceExample obj = new InterfaceExample();
        obj.calculate(10,20);
    }
}

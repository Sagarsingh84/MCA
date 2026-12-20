interface Calculate
{
    void add(int a,int b);
}
class LambdaExample
{
    public static void main(String[] args)
    {
        Calculate obj = (a,b) -> System.out.println(a+b);
        obj.add(10,20);
    }
}

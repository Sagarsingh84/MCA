class Parent
{
    void show()
    {
        System.out.println("Parent Class");
    }
}
class Child extends Parent
{
    void display()
    {
        System.out.println("Child Class");
    }
}
class Inheritance
{
    public static void main(String[] args)
    {
        Child obj = new Child();
        obj.show();
        obj.display();
    }
}

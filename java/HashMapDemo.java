import java.util.HashMap;
class HashMapDemo
{
    public static void main(String[] args)
    {
        HashMap<Integer,String> cities = new HashMap<>();
        cities.put(1,"Pune");
        cities.put(2,"Mumbai");
        cities.put(3,"Nagpur");
        System.out.println(cities);
        cities.remove(2);
        System.out.println(cities);
    }
}

import java.util.TreeMap;
class TreeMapDemo
{
    public static void main(String[] args)
    {
        TreeMap<Integer,String> cities = new TreeMap<>();
        cities.put(3,"Pune");
        cities.put(1,"Mumbai");
        cities.put(2,"Nagpur");
        System.out.println(cities);
        cities.remove(1);
        System.out.println(cities);
    }
}

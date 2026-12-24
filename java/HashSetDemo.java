import java.util.HashSet;
class HashSetDemo
{
    public static void main(String[] args)
    {
        HashSet<String> cities = new HashSet<>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Nagpur");
        cities.add("Pune");
        System.out.println(cities);
        cities.remove("Mumbai");
        System.out.println(cities);
    }
}

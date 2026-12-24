import java.util.TreeSet;
class TreeSetDemo
{
    public static void main(String[] args)
    {
        TreeSet<String> cities = new TreeSet<>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Nagpur");
        cities.add("Pune");
        System.out.println(cities);
        cities.remove("Mumbai");
        System.out.println(cities);
    }
}

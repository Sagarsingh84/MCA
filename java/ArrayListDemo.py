import java.util.ArrayList;
public class ArrayListDemo
{y
    public static void main(String[] args)
    {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Nagpur");
        cities.add(0,"Nashik");
        cities.add("Kolhapur");
        System.out.println(cities);
        cities.remove(0);
        System.out.println(cities);
    }
}

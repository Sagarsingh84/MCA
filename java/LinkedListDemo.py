import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();

        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Nagpur");

        cities.addFirst("Nashik");
        cities.addLast("Kolhapur");

        System.out.println(cities);

        cities.removeFirst();

        System.out.println(cities);
    }
}

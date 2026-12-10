import java.util.*;

public class HashMaps {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Ahad");
        map.put(2, "Rahul");
        map.put(3, "Atharva");
        map.put(2, "Sarthak");

        System.out.println(map);

        System.out.println(map.get(1));

        for(Integer key : map.keySet()) {
            System.out.println(key + " " + map.get(key));
        }

        for(String value : map.values()) {
            System.out.println(value);
        }

        for(Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        LinkedHashMap<Integer, String> lmap = new LinkedHashMap<>();

        lmap.put(1, "Java");
        lmap.put(2, "Python");
        lmap.put(3, "Cpp");

        System.out.println(lmap);

        TreeMap<Integer, String> tmap = new TreeMap<>();

        tmap.put(1, "Ahad");
        tmap.put(3, "Atharva");
        tmap.put(2, "Sarthak");
        tmap.put(4, "Dhiraj");

        System.out.println(tmap);
    }
}

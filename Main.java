import java.util.HashMap;
import java.util.LinkedHashMap;
class Main{
    public static void main(String[] args){
        LinkedHashMap<String,Integer>map = new LinkedHashMap<>();
        map.put("Key1", 10);
        map.put("Key2",20);
        map.put("Key3",30);
        map.put("Key4",40);
        map.put("Key5",50);
        System.out.println(map);
        System.out.println(map.get("Key1"));
        map.remove("Key1");
        System.out.println(map);
        System.out.println(map.size());
        map.clear();
        System.out.println(map);

    }
}
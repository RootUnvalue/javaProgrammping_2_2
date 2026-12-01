package week13.ch15.sec04.exam01;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class HashMapExample {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        map.put("신용권", 85);
        map.put("홍길동", 90);
        map.put("동장군", 80);
        map.put("홍길동", 95);

        System.out.println("총 entry 수 :  " + map.size());
        System.out.println();

        String key = "홍길동";
        System.out.println(key + " -> " +  map.get(key));
        System.out.println();

        Set<String> keys = map.keySet();
        Iterator<String> it = keys.iterator();
        while (it.hasNext()) {
            String k =  it.next();
            System.out.println(k + " -> " + map.get(k));
        }

        Set<Entry<String, Integer>> entrySet = map.entrySet();
        Iterator<Entry<String, Integer>> it2 = entrySet.iterator();
        while (it2.hasNext()) {
            Entry<String, Integer> entry = it2.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();

        map.remove("홍길돌");
        System.out.println("총 entry 수 : " + map.size());
    }
}

package main.java.javaCode.collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

//Hash map is maintaining insertion order
public class Hashmap {
    public static void main(String[] args) {
        HashMap<Integer,String>m=new HashMap<>();
        m.put(1,"Delhi");
        m.put(2,"Pune");
        m.put(3,null);
        m.put(null,"Delhi");
        m.remove(3);//to remove value with key
        System.out.println(m);
        //for-each for values
        for (String s:m.values()){
            System.out.println(s);
        }
        //using for each loop for keys
        for (Integer i : m.keySet()) {
            System.out.println(m.get(i));
        }
        //for each loop for key and pair
        for (Map.Entry<Integer,String>keys:m.entrySet()){
            System.out.println(keys.getKey()+":"+keys.getValue());
        }
        //iterator for hashmap
        Iterator<Map.Entry<Integer,String>>it=m.entrySet().iterator();
        while (it.hasNext()){
            Map.Entry<Integer,String>entry=it.next();
            System.out.println(entry.getKey()+" "+entry.getValue());
        }

    }
}

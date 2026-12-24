package main.java.javaCode.collection;

import java.util.Iterator;
import java.util.Map;

public class Hashtable {
    public static void main(String[] args) {
        //Hashtable
        java.util.Hashtable<Integer,String> ht=new java.util.Hashtable<>();
        ht.put(1,"Java");
        //ht.put(null,"C++"); null key is not allowed in Hashtable
        try {
            ht.put(3,null);//Hashtable is not allowed null value
        } catch (Exception e) {
            System.out.println("Null Pointer Exception: "+e.getMessage());
        }
        ht.put(2,"Selenium");
        System.out.println(ht);
        //for-each loop for hashtable
        for (Map.Entry<Integer,String>m: ht.entrySet()){
            System.out.println(m.getKey()+" "+m.getValue());
        }
        // iterator for hashtable
        Iterator<Map.Entry<Integer,String>>it=ht.entrySet().iterator();
        while (it.hasNext()){
            Map.Entry<Integer,String>entry=it.next();
            System.out.println(entry.getKey()+" "+entry.getValue());
        }

    }
}

package main.java.javaCode.StringCode;

import java.util.*;

public class StateCitySort {
    public static void main(String[] args) {
        Map<String, List<String>>statCity=new HashMap<>();
        statCity.put("MH", new ArrayList<>(Arrays.asList("PUN","MUM","KOL")));
        statCity.put("UP", new ArrayList<>(Arrays.asList("LKO","GOP","CPJ")));
        statCity.put("RJ", new ArrayList<>(Arrays.asList("RAJ","Kota","UAD")));
        System.out.println(statCity);
        //Collect all states and sort
        List<String>state=new ArrayList<>(statCity.keySet());
        Collections.sort(state);

        for (String states:state){
            List<String>cities=new ArrayList<>(statCity.get(states));
            Collections.sort(cities);

            System.out.println(states+"->"+cities);
        }
    }
}

import java.io.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List.*;


public class DataDefine {

    public static void main(String [] args) {

        int[] i = new int[10];
        int[] I = new int[]{1, 2, 3};
        String[] s = new String[20];
        String[] S = new String[]{"a", "b"};
        ArrayList<Integer> Al = new ArrayList<Integer>();
        Al.add(10);
        System.out.println("Al-" + Al.getFirst());
        ArrayList<String> AS = new ArrayList<>();
        AS.add("TWENTY");
        System.out.println("AS-" + AS.get(0));

        List<String[]> List= new ArrayList<>();
        List.add(new String[]{"Array","OF","Strings"});
        System.out.println(" List-" + List.get(0)[0]);

        LinkedList<String[]> Link = new LinkedList<>();
        Link.add(new String[]{"This" ,"will", "print"," in Order"});
        System.out.println("Link-"+  Link.get(0)[0]);

        HashMap<Integer,String> hm = new HashMap<Integer,String>();
       hm.put(0,"ajay");
       hm.put(1,"Thota");
       //java 8
        hm.forEach((key,value) -> System.out.println(key +"="+value));



    }





}
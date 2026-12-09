import java.util.*;
import java.io.*;

public class PatternMatching {

    //Pattern Matching for switch (JEP 441).
    // Switch expressions and statements can match against object types,
    // handle null directly, and refine matches with when guards

    public static void main (String []  args){
        Integer I=1;
        String S="Hello";
        System.out.println(formatObject(I));
        System.out.println(formatObject(S));

        


    }

    static String formatObject(Object obj){
        return switch (obj){
            case null -> "Null value ";
            case Integer i when i > 0 -> " positive Integer ";
            case Integer i -> " Negative Integer";
            case String s -> " String of length "+s + " is " + s.length();
            default -> " other object";


        };





    }
    record Point(int x, int y) {}
    static void printCoordinates(Object obj) {
        if (obj instanceof Point(int x, int y)) {
            System.out.println("X: " + x + ", Y: " + y);
        }
    }



}

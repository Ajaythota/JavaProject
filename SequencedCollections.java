import java.util.*;
import java.io.*;


public class SequencedCollections
{

    //Sequenced Collections (JEP 431).
    // New interfaces (SequencedCollection, SequencedSet, SequencedMap)
    // provide uniform methods like getFirst(), getLast(),
    // and reversed() for collections with a defined encounter order


    public static void main (String [] args) {

        LinkedList<String>  SC= new LinkedList<String>();
        SC.add("First");
        SC.add("Middle");
        SC.add("Last");

        System.out.println(" Original Linked list " +  SC);
        System.out.println( "get first " + SC.getFirst());
        System.out.println(" get last " + SC.getLast());
        System.out.println("reversed  " +SC.reversed());

        System.out.println("reversed  " + SC.get(0));



    }

}

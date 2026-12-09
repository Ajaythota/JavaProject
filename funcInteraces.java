import java.io.*;
import  java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;


public abstract class funcInteraces {
//predicate
public static void main(String [] args){

    Predicate<Integer> isEven =
            num -> num % 2 ==0;

    System.out.println(isEven.test(31));

}
 //   performs an action on it without returning any result.  used for printing

  Consumer <String> display=
          name -> System.out.println("Hello " + name);
                //display.accept("Ajay") ;

Supplier <String> message=
        ()-> " This is a supplier interace";

    // System.out.println(message.get()  );



}

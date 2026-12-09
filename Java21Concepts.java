import java.util.*;
import java.util.stream.*;
import java.lang.Thread.*;

public class Java21Concepts {


    public static void main (String [] args){
        for ( int i =0; i <10; i++){

            Thread.startVirtualThread(  () ->
                    {
                        System.out.println(" Virtual Thread " + Thread.currentThread().getName()  );
                    }


                );
            }
        }



    }


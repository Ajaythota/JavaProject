import java.util.*;

class Primes {

    void primeNum(String [] a ) {

        for (int i = 0; i < a.length; i++) {
            int A =Integer.valueOf(a[i]);
            boolean isPrime = true;
            if (A > 2) {
                for (int j = 2; j <= A / 2; j++) {

                    if (A % j == 0) {
                        isPrime = false;
                        break;
                    }


                }


            } else
                isPrime = true;

            if (isPrime)
                System.out.println(a[i] + " is prime");
            else
                System.out.println(a[i] + " is NOT prime");

        }


    }


}





public class primeNumber {


    public static void main(String [] args){
        Primes pn= new Primes();

           pn.primeNum(args); //O(sqrt(n))


        /**
         for( int i=0;i< args.length;i++){
         ArrayList<Integer> arg= new ArrayList<>();
         arg.add(Integer.valueOf(args[i]));



         } **/


    }
}

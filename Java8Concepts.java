import java.util.ArrayList;
import java.util.List;
import java.util.stream.*;

class MethodReference{
  static void square(int n ){
      System.out.println(" method referenc " + n*n);

  }
  }
interface mathOperate{
  int operate( int a , int b);
  default void funcInter(){

      System.out.println(" Thi is a functional reference");
  }
}

interface Greetings{

     public void sayHello();
}


public class Java8Concepts{

    public static void main(String [] args){


        ArrayList<Integer> lp= new ArrayList<Integer>();
        for ( int i=0;i<5 ;i++)
            lp.add(i);

        // Internal loop
        lp.forEach( n -> {System.out.println(" Internal loop" + n);});

        //Method reference
        lp.forEach(MethodReference::square);

        //Lambda expression
        Greetings g=() -> {System.out.println(" this is lamda expresion");};
        g.sayHello();

        mathOperate add= ( int a, int b) -> (a+b);
        mathOperate multiple = ( int a , int b) -> a*b;

        System.out.println(add.operate(2,6));
        System.out.println(multiple.operate(3,7));
               //System.out.println(" this is"+ )

        List<String>  st= new ArrayList<String>();
        st.add("Test");
        st.add("Streams");

        Stream <String> stream1 = st.stream();
        stream1.forEach(System.out::println);

     List<Integer> Pst= new ArrayList<Integer>();
      for( int j=1;j<10;j++)
          Pst.add(j*j);
      Stream <Integer> Pstream=  Pst.stream();

      Pstream.parallel().forEach(n->{System.out.println(" parallel stream "+ n + Thread.currentThread().getName());});


    }
}

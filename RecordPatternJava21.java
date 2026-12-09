public class RecordPatternJava21 {


    // Record patterns in Java 21 -
// Before Java 21, you had to match the record type first
// and then call its accessor methods manually. With record patterns,
// you list the component variables inside parentheses right next to the record name

record Point (int x , int y){}

    public static void main (String [] args){

    Object Obj = new Point(10,20);

    if(Obj instanceof Point p)
        System.out.println(" Old way : X " + p.x + " Y " + p.y);

     if (Obj instanceof  Point(int x, int y))
         System.out.println(" Record pattern Java 21 X " + x + "Y" + y );

    //Record Pattern




    }

}

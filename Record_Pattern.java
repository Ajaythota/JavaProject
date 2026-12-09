public class Record_Pattern {

        // Record patterns in Java 21 -
// Before Java 21, you had to match the record type first
// and then call its accessor methods manually. With record patterns,
// you list the component variables inside parentheses right next to the record name

        record Point (int x , int y){}


        public static void main (String [] args){
//Record Pattern
            Object Obj = new Point(10,20);
            if(Obj instanceof Point p)
                System.out.println(" Old way : X " + p.x + " Y " + p.y);
            if (Obj instanceof  Point(int x, int y))
                System.out.println(" Record pattern Java 21 X " + x + "Y" + y );


            //Nested Record Pattern
            Line myline = new Line( new Cord(10,20), new Cord(30,40));
             PrintLineDetails(myline);

            }
             record Cord (int x , int y){}
            record Line(Cord start, Cord end){}

            public  static void PrintLineDetails(Object obj1) {

                if (obj1 instanceof Line(Cord(int a, int b), Cord(int c, int d))) {
                    System.out.println(" Line goes from " + a + b + c + d);

                }

            }

    }



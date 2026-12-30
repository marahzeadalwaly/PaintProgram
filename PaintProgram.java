import java.util.Scanner;
import paintprogram.Shape;

public class PaintProgram {

    public static void main(String[] args) {
     String choice;
     Scanner input = new Scanner(System.in);
     Shape x = null;
     while(true){
       System.out.println("\t\t<------------------------------------------------------------>");
       System.out.println("\t\t<---------------------****Paint Menu****--------------------->");
       System.out.println("\t\t<------------------------------------------------------------>");
       System.out.println("\t\t<[C,S,G] -Choose a new shape (C:Circle ,S:Square ,G:Triangle)>");
       System.out.println("\t\t<[T]     -Set Attributes                                     >");
       System.out.println("\t\t<[A]     -Compute Area                                       >");
       System.out.println("\t\t<[P]     -Compute Perimeter                                  >");
       System.out.println("\t\t<[E]     -Exit the program                                   >");
       System.out.println("\t\t<------------------------------------------------------------>");
       System.out.println(" Enter your choice ");
       choice = input.next();
       switch(choice){
           case "C":
           case "c": x = new Circle();
           break;
           case "S":
           case "s": x = new Square();
           break;
           case "G":
           case "g": x = new Triangle();
           break;
           case "T":
           case "t":if(x!=null) x.setData();
           break;
           case "A":
           case "a": if(x!=null) System.out.println(" The area of current shape is " + x.getArea());
           break;
           case "P":
           case "p": if(x!=null) System.out.println(" The perimeter of current shape is " + x.getPerimeter());
           break;
           case "E":
           case "e": System.exit(0);
           break;
           
                          
       }       

    }
    
}
}
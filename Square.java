import java.util.Scanner;
import paintprogram.Shape;

public class Square extends Shape{
    private double side; 
    
    public Square(){
       this(0,"Black");
    }
     public Square(double side,String color){
         super(color);
        this.side = side;
    }
      
    @Override
    public  double getArea(){
      return side * side ;
    }
    @Override
    public double getPerimeter(){
        return 4 * side ;    
    }
    @Override
    public  void setData(){
        Scanner input = new Scanner(System.in);
        System.out.println(" Enter new color for the square,The current color is " + this.getColor());
        this.setColor(input.nextLine());
        System.out.println(" Enter new side for the square ,The current side is " + this.side);
        this.side = input.nextDouble();
    }
    
    
}

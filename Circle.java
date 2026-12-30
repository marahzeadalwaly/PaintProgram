import java.util.Scanner;
import paintprogram.Shape;

public class Circle extends Shape {
    private double radius;
    
    public Circle(){
        this(0,"Black");
    }
    public Circle(double radius,String color){
        super(color);
        this.radius = radius;
      
    }
    
    
    @Override
    public  double getArea(){
      return radius * radius * Math.PI;
    }
    @Override
    public double getPerimeter(){
        return 2 * radius * Math.PI;    
    }
    @Override
    public  void setData(){
        Scanner input = new Scanner(System.in);
        System.out.println(" Enter new color for the circle,The current color is " + this.getColor());
        this.setColor(input.nextLine());
        System.out.println(" Enter new radius for the circle,The current radius is " + this.radius);
        this.radius = input.nextDouble();
    }
    
    
}

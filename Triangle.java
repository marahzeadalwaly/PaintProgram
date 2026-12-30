import java.util.Scanner;
import paintprogram.Shape;

public class Triangle extends Shape {
    private double base; 
    private double high;
    private double side1,side2; 
  
    public Triangle(){
       this(0,0,0,"Black");
    }
     public Triangle(double base,double side1,double side2,String color){
         super(color);
        this.base = base;
        this.side1 = side1;
        this.side2 = side2;   
        this.high = computeHigh(this.base, this.side1, this.side2);
       
    }
     public static double computeHigh(double base, double side1, double side2) {
        if (base <= 0 || side1 <= 0 || side2 <= 0 || base + side1 <= side2 ||base + side2 <= side1 ||side1 + side2 <= base) {
            return 0;
        }
        double x = (side1 * side1 - side2 * side2 + base * base) / (2.0 * base);
        double insideSqrt = (side1 * side1) - (x * x);

        return insideSqrt > 0 ? Math.sqrt(insideSqrt) : 0;
    }
    @Override
    public  double getArea(){
      return 0.5 * base * high ;
    }
    @Override
    public double getPerimeter(){
        return base + side1 + side2 ;    
    }
    @Override
    public  void setData(){
        Scanner input = new Scanner(System.in);
        System.out.println(" Enter new color for the triangle ,The current color is " + this.getColor());
        this.setColor(input.nextLine());
        System.out.println(" Enter new  first side for the triangle  ,The current side is " + this.side1);
        this.side1 = input.nextDouble();
        System.out.println(" Enter new seconed side  for the triangle  ,The current side is " + this.side2);
        this.side2 = input.nextDouble();
        System.out.println(" Enter new base for the triangle ,The current base is " + this.base);
        this.base = input.nextDouble();
        this.high = computeHigh(this.base, this.side1, this.side2) ;
        
    }
    
    
}

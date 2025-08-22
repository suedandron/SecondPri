package iuh.fit.se;
import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.print("nhap do dai: ");
            double lenght=sc.nextDouble();
            System.out.print("nhap do rong: ");
            double width=sc.nextDouble();
            Rectangle rect = new Rectangle(lenght, width);
            System.out.print("area: " + rect.getArea());
            System.out.print("perimeter: " + rect.getPerimeter());
            System.out.print("rectangle: " + rect.toString());
        }
        catch(IllegalArgumentException e){
            System.out.println("error: " + e.getMessage());
        }finally{
            sc.close();
        }
    }
    
}

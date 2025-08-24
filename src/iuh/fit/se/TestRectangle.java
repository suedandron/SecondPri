package iuh.fit.se;
import java.util.Scanner;


public class TestRectangle {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        try {
	
	            System.out.print("Nhap chieu rong (width): ");
	            double width = scanner.nextDouble();

	   
	            System.out.print("Nhap chieu cao (height): ");
	            double height = scanner.nextDouble();
  Rectangle rect = new Rectangle(width, height);

	            System.out.println("Chieu rong: " + rect.getwidth());
	            System.out.println("Chieu cao: " + rect.getlenght());
	            System.out.println("Dien tich: " + rect.getArea());
	            System.out.println("Chu vi: " + rect.getPerimeter());

	        } catch (IllegalArgumentException e) {
	            System.out.println("Loi: " + e.getMessage());
	        } finally {
	            scanner.close();
	        }
	    }
	}


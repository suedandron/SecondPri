import java.util.Scanner;
public class dientich {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap ban kinh = ");
        double r = sc.nextDouble();
        double area = Math.PI * r * r; 
        System.out.printf("dien tich hinh tron= %.4f%n", area);
        sc.close();
    }
}

    


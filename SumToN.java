import java.util.Scanner;
public class SumToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap n ");
        long n = sc.nextLong();
        long sum = n * (n + 1) / 2; // Công thức Gauss
        System.out.println("tong tu 1 den n la" + n + " = " + sum);
        sc.close();
    }
}

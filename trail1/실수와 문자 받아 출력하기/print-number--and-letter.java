import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        float a = sc.nextFloat(), b = sc.nextFloat();
        System.out.printf("%c\n%.2f\n%.2f", c, a, b);
    }
}
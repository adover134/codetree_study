import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        float a = sc.nextFloat(), b = sc.nextFloat();
        if (a >= 1.0f && b >= 1.0f) System.out.println("High");
        else if (a >= 0.5f && b >= 0.5f) System.out.println("Middle");
        else System.out.println("Low");
    }
}
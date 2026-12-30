import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int a = 0, b = 0;
        if (A < B) a = 1;
        else a = 0;
        if (A == B) b = 1;
        else b = 0;
        System.out.println(a + " " + b);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), t = 0;
        int r1 = 0, r2 = 0;
        if (a <= b && a <= c) r1 = 1;
        if (a == b && a == c) r2 = 1;
        System.out.println(r1 + " " + r2);
    }
}
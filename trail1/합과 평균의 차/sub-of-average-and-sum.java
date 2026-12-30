import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int s = a + b + c, avg = s / 3;
        System.out.println(s);
        System.out.println(avg);
        System.out.println(s - avg);
    }
}
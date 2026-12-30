import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), t = 0;
        if (a > b){
            t = a;
            a = b;
            b = t;
        }
        if (a > c) System.out.println(c);
        else System.out.println(a);
    }
}
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), temp = 0;
        temp = a;
        a = b;
        b = temp;
        System.out.println(a + " " + b);
    }
}
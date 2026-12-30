import java.util.Scanner;

public class Main {
    public static void print(String s) {
        System.out.println(s);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        if (A % 3 == 0) print("YES");
        else print("NO");
        if (A % 5 == 0) print("YES");
        else print("NO");
    }
}
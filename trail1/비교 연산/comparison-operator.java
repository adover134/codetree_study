import java.util.Scanner;

public class Main {
    public static void print(int i){
        System.out.println(i);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        if (A >= B) print(1);
        else print(0);
        if (A > B) print(1);
        else print(0);
        if (B >= A) print(1);
        else print(0);
        if (B > A) print(1);
        else print(0);
        if (A == B) print(1);
        else print(0);
        if (A != B) print(1);
        else print(0);
    }
}
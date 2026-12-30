import java.util.Scanner;

public class Main {
    public static void print(String s){
        System.out.println(s);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        if (a % 2 == 0) print("even");
        else print("odd");
        if (b % 2 == 0) print("even");
        else print("odd");
    }
}
import java.util.Scanner;

public class Main {
    public static void print(int i){
        System.out.println(i);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a < b){
            if (b < c) print(c);
            else print(b);
        }
        else {
            if (a < c) print(c);
            else print(a);
        }
    }
}
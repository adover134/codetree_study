import java.util.Scanner;

public class Main {
    public static void print(String s){
        System.out.println(s);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if (N >= 3000) print("book");
        else if (N >= 1000) print("mask");
        else if (N >= 500) print("pen");
        else print("no");
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String []input = sc.next().split(":");
        int h = Integer.parseInt(input[0]), m = Integer.parseInt(input[1]);
        System.out.println((h+1)+":"+m);
    }
}
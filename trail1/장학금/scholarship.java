import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int mid = sc.nextInt(), fin = sc.nextInt();
        if (mid >= 90){
            if (fin >= 95) System.out.println(100000);
            else if (fin >= 90) System.out.println(50000);
            else System.out.println(0);
        }
        else System.out.println(0);
    }
}
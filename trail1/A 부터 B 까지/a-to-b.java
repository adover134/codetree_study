import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        while (A <= B){
            System.out.printf("%d ", A);
            if (A % 2 == 0) A += 3;
            else A *= 2;
        }
    }
}
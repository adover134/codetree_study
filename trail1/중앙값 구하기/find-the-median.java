import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt(), C = sc.nextInt(), T = 0;
        if (A > B){
            T = A;
            A = B;
            B = T;
        }
        if (C > B) System.out.println(B);
        else{
            if (A > C) System.out.println(A);
            else System.out.println(C);
        }
    }
}
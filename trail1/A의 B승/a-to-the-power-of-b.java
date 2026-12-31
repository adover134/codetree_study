import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int mul = A;
        for (int i = 1; i < B; i++){
            mul *= A; 
        }
        if (B == 0) mul = 1;
        System.out.println(mul);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        if (A > 0){
            for (int i = 1; i <= B; i++){
                System.out.printf("%d", A);
            }
        }
        else System.out.println(0);
    }
}
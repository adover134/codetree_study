import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        boolean found = false;
        for (int i = A; i <= B; i++){
            if (1920 % i == 0 && 2880 % i == 0) {
                System.out.println(1);
                found = true;
                break;
            }
        }
        if (found == false) System.out.println(0);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        boolean found = false;
        for (int i = 2; i < N; i++){
            if (N % i == 0){
                found = true;
                System.out.println('C');
                break;
            }
            if (N / i < i) break;
        }
        if (found == false) System.out.println('P');
    }
}
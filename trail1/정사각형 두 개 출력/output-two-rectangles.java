import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.printf("*");
            }
            System.out.println();
        }
        System.out.println();
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.printf("*");
            }
            System.out.println();
        }
    }
}
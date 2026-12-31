import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = N; i > 0; i--){
            for (int j = 1; j <= i; j++){
                for(int k = 0; k < i; k++){
                    System.out.printf("*");
                }
                System.out.printf(" ");
            }
            System.out.println();
        }
    }
}
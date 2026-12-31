import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int multi = 1;
        for(int i = A; i <= B; i++){
            multi *= i;
        }
        System.out.println(multi);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int area = N * N;
        System.out.println(area);
        if (N < 5){
            System.out.println("tiny");
        }
    }
}
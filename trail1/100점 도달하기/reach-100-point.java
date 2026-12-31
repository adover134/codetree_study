import java.util.Scanner;

public class Main {
    public static void print(char c){
        System.out.printf("%c ", c);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = N; i<= 100; i++){
            if (i >= 90) print('A');
            else if (i >= 80) print('B');
            else if (i >= 70) print('C');
            else if (i >= 60) print('D');
            else print('F');
        }
    }
}
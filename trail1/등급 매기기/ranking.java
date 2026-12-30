import java.util.Scanner;
public class Main {
    public static void print(char N){
        System.out.println(N);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if (N >= 90) print('A');
        else if (N >= 80) print('B');
        else if (N >= 70) print('C');
        else if (N >= 60) print('D');
        else print('F');
    }
}
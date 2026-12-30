import java.util.Scanner;
public class Main {
    public static void print(char c){
        System.out.println(c);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a == 5) print('A');
        else if (a % 2 == 0) print('B');
    }
}
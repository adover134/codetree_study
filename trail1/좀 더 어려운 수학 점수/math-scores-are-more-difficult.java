import java.util.Scanner;

public class Main {
    public static void print(char c){
        System.out.println(c);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int Am = sc.nextInt(), Ae = sc.nextInt();
        int Bm = sc.nextInt(), Be = sc.nextInt();
        if (Am > Bm) print('A');
        else if (Am < Bm) print('B');
        else {
            if (Ae > Be) print('A');
            else print('B');
        }
    }
}
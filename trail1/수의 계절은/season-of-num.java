import java.util.Scanner;

public class Main {
    public static void print(String s){
        System.out.println(s);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        if (M >= 3 && M <= 5) print("Spring");
        else if (M >= 6 && M <= 8) print("Summer");
        else if (M >= 9 && M <= 11) print("Fall");
        else print("Winter");
    }
}
import java.util.Scanner;

public class Main {
    public static void print(String s){
        System.out.println(s);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char c = s.charAt(0);
        if (c == 'S')print("Superior");
        else if (c == 'A')print("Excellent");
        else if (c == 'B')print("Good");
        else if (c == 'C')print("Usually");
        else if (c == 'D')print("Effort");
        else print("Failure");
    }
}
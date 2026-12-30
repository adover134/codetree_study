import java.util.Scanner;

public class Main {
    public static char getState(char s, int t){
        char state = 'A';
        if (s == 'Y'){
            if (t >= 37) state = 'A';
            else state = 'C';
        }
        else {
            if (t >= 37) state = 'B';
            else state = 'D';
        }
        return state;
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        char s1 = sc.next().charAt(0);
        int t1 = sc.nextInt();
        char s2 = sc.next().charAt(0);
        int t2 = sc.nextInt();
        char s3 = sc.next().charAt(0);
        int t3 = sc.nextInt();
        char r1 = getState(s1, t1), r2 = getState(s2, t2), r3 = getState(s3, t3);
        if ((r1 == 'A' && r2 == 'A') || (r1 == 'A' && r3 == 'A') || (r2 == 'A' && r3 == 'A'))
            System.out.println('E');
        else System.out.println('N');
    }
}
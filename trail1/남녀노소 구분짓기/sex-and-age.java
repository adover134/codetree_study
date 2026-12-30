import java.util.Scanner;
public class Main {
    public static void print(String s){
        System.out.println(s);
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt(), a = sc.nextInt();
        if (s == 0){
            if (a >= 19){
                print("MAN");
            }
            else print("BOY");
        }
        else{
            if (a >= 19){
                print("WOMAN");
            }
            else print("GIRL");
        }
    }
}
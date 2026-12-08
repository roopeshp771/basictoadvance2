import java.util.Scanner;
public class Endingzero {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        if(n%10 == 0){
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}

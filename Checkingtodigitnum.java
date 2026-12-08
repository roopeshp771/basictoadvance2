import java.util.Scanner;
public class Checkingtodigitnum {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        if(n<=99 && n>=10){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}

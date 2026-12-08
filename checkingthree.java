import java.util.Scanner;
public class checkingthree{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        if(n<=999 && n>=100 && n%2==0 && n%5==0 && n%10==0 ){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}

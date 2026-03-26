import java.util.Scanner;
public class Fibonacci {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n==0){
            System.out.print(0);
            return;
        }
        if(n<=2){
            System.out.print(1);
            return;
        }
        int a=0;
        int b=1;
        int t=0;
        for(int i=3;i<=n;i++){
            t=a+b;
            a=b;
            b=t;
        }
        System.out.print(t);

    }
    
}

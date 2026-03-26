import java.util.Scanner;
public class Ternary {
     public static void main(String gs[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int l=(a>b)?((a>c)?a:c):(b>c?b:c);
        //int l=(a>b&&a>c)?a:((b>c)?b:c); or
        //int m=(a>b)?a:b;
        //int l=(m>c)?m:c;
        System.out.print(l);
    }
}

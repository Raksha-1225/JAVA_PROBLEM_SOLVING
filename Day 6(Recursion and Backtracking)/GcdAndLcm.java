import java.util.Scanner;
public class GcdAndLcm {
    public static int findGCD(int a,int b){
        if(b==0){
            return a;
        }
        return findGCD(b,a%b);
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int gcd=findGCD(a,b);
        System.out.println(gcd);
        int lcm=(a*b)/gcd;
        System.out.print(lcm);
    }

    
}

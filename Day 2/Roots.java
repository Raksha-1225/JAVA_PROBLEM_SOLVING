import java.util.Scanner;
public class Roots {
    public static void roots(double a,double b,double c){
        double d=(b*b)-(4*a*c);
        if(d>0){
            double r1=((-b)-Math.sqrt(d))/(2*a);
            double r2=((-b)+Math.sqrt(d))/(2*a);
            System.out.println("Root1: "+r1);
            System.out.print("Root2: "+r2);
        }
        else if(d==0){
            double rt=(-b)/(2*a);
            System.out.print(rt);
        }
        else{
            System.out.print("Imaginary roots");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();
        roots(a,b,c);

    }
}

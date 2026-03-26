import java.util.Scanner;
public class Profit {
    public static void main(String args[]){
        //find the total profit
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();//no.of copies
        int b=sc.nextInt();//cost per copy
        int c=sc.nextInt();//cost for printing 1 copy
        int p=(a*b)-((a*c)+100);//100 is the amount spent for storage and delivery
        System.out.print(p);
    }
}

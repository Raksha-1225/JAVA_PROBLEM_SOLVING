import java.util.Scanner;
public class Reverse {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int rev=((n%10)*1000);
        n=n/10;
        rev=rev+((n%10)*100);
        n=n/10;
        rev=rev+((n%10)*10);
        n=n/10;
        rev=rev+n;
        System.out.print(rev);

    }
}

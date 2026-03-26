import java.util.Scanner;
public class Karatsuba{
    public static int getNumDigits(int x){
        int count=0;
        while(x>0){
            count++;
            x=x/10;
        }
        return count;
    }
    public static int karatSuba(int x,int y){
        if(x<10||y<10){
            return x*y;
        }
        int m=Math.max(getNumDigits(x),getNumDigits(y));
        int halfM=m/2;
        int powerOf10=(int)(Math.pow(10,halfM));
        int a=x/powerOf10;
        int b=x%powerOf10;
        int c=y/powerOf10;
        int d=y%powerOf10;
        int ac=karatSuba(a,c);
        int bd=karatSuba(b,d);
        int abcd=karatSuba(a+b,c+d);
        int res=abcd-bd-ac;
        return ac*(int)(Math.pow(10,2*halfM))+res*(int)(Math.pow(10,halfM))+bd;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.print(karatSuba(x,y));
    }
}
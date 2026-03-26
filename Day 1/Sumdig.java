import java.util.Scanner;
public class Sumdig {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=0;
        int r=n;
        while(r!=0){
             s=s+r%10;
             r=r/10;
        }
        System.out.println(s);
        int m=sc.nextInt();
        int sm=0;
        while(m!=0){
            sm=sm+m%10;
            m=m/10;
            if(sm>9&&m==0){
                m=sm;
                sm=0;
            }
        }
        System.out.print(sm);

    }
    
}

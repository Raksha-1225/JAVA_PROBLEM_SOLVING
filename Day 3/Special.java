
import java.util.Scanner;
public class Special {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int st=sc.nextInt();
        int ed=sc.nextInt();
        for(int i=st;i<=ed;i++){
            int s=0;
            int p=1;
            int a=i;
            while(a!=0){
                int r=a%10;
                s=s+r;
                p=p*r;
                a=a/10;
            }
            int sp=s+p;
            if(i==sp){
                System.out.println(i);
            }

        }
    }
    
}

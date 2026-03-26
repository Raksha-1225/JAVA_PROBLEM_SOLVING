import java.util.Scanner;
public class Strong {

    public static int fact(int r){
        int p=1;
        for(int i=2;i<=r;i++){
            p=p*i;
        }
        return p;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=0;
        int t=n;
        while(t!=0){
            int r=t%10;
            s=s+fact(r);
            t=t/10;
        }
        if(s==n){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
    
}

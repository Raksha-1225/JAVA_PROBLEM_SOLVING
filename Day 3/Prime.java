import java.util.Scanner;
public class Prime {
    public static void checkPrime(int n){
        boolean b[]=new boolean[n+1];
        for(int i=0;i<=n;i++){
            b[i]=true;
        }
        for(int i=2;i*i<=n;i++){
            if(b[i]){
                for(int j=i*i;j<=n;j=j+i){
                    b[j]=false;
                }
            }
        }
        for(int i=2;i<=n;i++){
            if(b[i]){
                System.out.print(i+" ");
            }
        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        checkPrime(n);

    }
    
}

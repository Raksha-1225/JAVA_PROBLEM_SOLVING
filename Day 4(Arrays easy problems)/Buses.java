import java.util.Scanner;
public class Buses {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int a[]=new int[n];
        int b=1;
        int sum=0;
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            if(sum+a[i]<=m){
                sum=sum+a[i];
                continue;
            }
            else{
                b++;
                sum=a[i];
            }

        }
        System.out.print(b);
        
        

    }
    
}

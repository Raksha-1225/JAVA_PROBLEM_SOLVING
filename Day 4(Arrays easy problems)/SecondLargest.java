import java.util.Scanner;
public class SecondLargest {
    public static int scd(int n,int[] a){
        int m=0;
        for(int i=0;i<n;i++){
            if(a[i]>m){
                m=a[i];
            }
        }
        int sm=0;
        for(int i=0;i<n;i++){
            if(a[i]<m&&a[i]>sm){
                sm=a[i];
            }
        }
        return sm;

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.print(scd(n,a));
    }
    
}

import java.util.Scanner;
public class Maximumprod {
    public static int max(int a[],int n){
        int maxProd=a[0];
        int minProd=a[0];
        int max=a[0];
        int c1,c2;
        for(int i=0;i<n;i++){
             c1=minProd*a[i];
             c2=maxProd*a[i];
             minProd=Math.min(a[i],Math.min(c1,c2));
             maxProd=Math.max(a[i],Math.max(c1,c2));
             max=Math.max(max,maxProd);
             
        }
        return max;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int mxProd=max(a,n);
        System.out.print(mxProd);

    }
    
}

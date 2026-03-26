import java.util.Scanner;
public class Equilibrium {
    public static int equi(int[] a,int n){
        int ls=0;
        int rs=0;
        int sum=0;
        for(int i=0;i<n;i++){
            sum=sum+a[i];
        }
        for(int i=1;i<n;i++){
            ls=ls+a[i-1];
            rs=sum-ls-a[i];
            if(ls==rs){
                return i;
            }
        }
        return -1;
        /*int idx=-1;                                 complexity --->On2
        for(int i=0;i<n;i++){
             int rs=0;
            int ls=0;
            for(int j=0;j<i;j++){
                ls=ls+a[j];
            }
            for(int j=i+1;j<n;j++){
                rs=rs+a[j];
            }
            if(ls==rs){
                return i;
            }
        }
        return idx;*/
    }
    public static void main(String arg[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int id=equi(a,n);
        System.out.print(id);
    }
    
}

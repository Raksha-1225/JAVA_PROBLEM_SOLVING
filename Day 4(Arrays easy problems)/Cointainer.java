import java.util.*;
public class Cointainer {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        int l=0;
        int r=n-1;
        while(l<=r){
            if(l==r){
                System.out.println(a[r]+" "+"0");
                return;
            }
            System.out.println(a[r]+" "+a[l]);
            l++;
            r--;
        }
    }
    
}

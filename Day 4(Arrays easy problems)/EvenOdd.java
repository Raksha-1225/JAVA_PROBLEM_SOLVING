import java.util.Scanner;
public class EvenOdd {
    public static void check(int a[],int n){
        int l=0;
        int r=n-1;
        while(l<=r){
            if(a[l]%2==0){
                l++;
            }
            else if(a[r]%2!=0){
                  r--;
            }
            else{
                int temp=a[l];
                a[l]=a[r];
                a[r]=temp;
                l++;
                r--;
            }

            }
        }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
        check(a,n);
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
    }
    
}

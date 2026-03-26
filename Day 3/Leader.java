import java.util.Scanner;
import java.util.Stack;
public class Leader {
    public static void ldr(int[] a,int n){
        Stack<Integer> st=new Stack<>();
        st.push(a[n-1]);
        int m=a[n-1];
        for(int i=n-2;i>=0;i--){
            if(a[i]>m){
                st.push(a[i]);
                m=a[i];
            }

        }
        if(!st.isEmpty()){
            System.out.print(st.pop()+" ");

        }

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
             a[i]=sc.nextInt();
        }
        ldr(a,n);
    }
    
}

import java.util.Scanner;
import java.util.Arrays;
public class MinimumDeletion {
    public static int findGcd(int a,int b){
        if(b==0){
            return a;
        }
        return findGcd(b,a%b);

    }
    public static int operations(int nums[],int numsDivide[]){
        Arrays.sort(nums);
        int gcd=numsDivide[0];
        for(int i=1;i<numsDivide.length;i++){
           gcd=findGcd(gcd,numsDivide[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(gcd%nums[i]==0 ){
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int numsDivide[]=new int[m];
        for(int i=0;i<m;i++){
            numsDivide[i]=sc.nextInt();
        }

        int res=operations(nums,numsDivide);
        System.out.print(res);
    }
    
}

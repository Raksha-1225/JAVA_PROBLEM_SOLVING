import java.util.Scanner;
public class DiagonalSum {
    public static void dsum(int a[][]){
        int sum=0;
        int n=a.length;
        for(int i=0;i<a.length;i++){
            sum=sum+a[i][i];
            sum=sum+a[i][n-1-i];
        }
        if(n%2!=0){
            sum=sum-a[n/2][n/2];
        }
        System.out.print(sum);

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                a[i][j]=sc.nextInt();
            }
        }
        dsum(a);


    }
    
}

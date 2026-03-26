import java.util.Scanner;
public class OnedimtoTwodim {
    public static int[][] construct2d(int a[],int r,int c){
        if((r*c)!=a.length){
            return new int[0][0];
        }
        int res[][]=new int[r][c];
        for(int i=0;i<a.length;i++){
            int row=i/c;
            int col=i%c;
            res[row][col]=a[i];

        }
        return res;
    }
    public static void main(String ars[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int oned[]=new int[n];
        for(int i=0;i<n;i++){
            oned[i]=sc.nextInt();
        }
        int r=sc.nextInt();
        int c=sc.nextInt();
        int[][] ans=construct2d(oned,r,c);
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
        

    }
    
}

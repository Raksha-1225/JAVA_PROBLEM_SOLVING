import java.util.Scanner;

public class CompatibleArray {
    public static String check(int a1[],int a2[]){
        for(int i=0;i<a1.length;i++){
            if(a1[i]>=a2[i]){
                continue;
            }
            return "Not Compatible";
        }
        return "Compatible";
    }
    

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        if(n1!=n2){
            System.out.print("Not Compatible");
            return;
        }
        int a1[]=new int[n1];
        int a2[]=new int[n2];
        for(int i=0;i<n1;i++){
            a1[i]=sc.nextInt();
        }
        for(int i=0;i<n2;i++){
            a2[i]=sc.nextInt();
        }
        System.out.print(check(a1,a2));

    }
    
}

import java.util.Scanner;
public class Vault {
 public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int pass=(n/1000)+(n%10);
    System.out.print(pass);
 }
    
}

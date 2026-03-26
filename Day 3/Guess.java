import java.util.Scanner;
public class Guess {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int secret=40;
        int n=sc.nextInt();
        do{
          if(n!=secret){
            System.out.println("Wrong guess.Try Again");
            n=sc.nextInt();
          }
          if(n==secret){
            System.out.println("Congrats..You Won");
          }
          
    
        }while(secret!=n);

    }
    
}

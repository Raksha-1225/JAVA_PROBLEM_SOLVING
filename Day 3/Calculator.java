import java.util.Scanner;
public class Calculator {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        char c=sc.next().charAt(0);
        switch(c){
            case '+':
                System.out.print(a+b);
                break;
            case '-':
                System.out.print(a-b);
                break;
            case '*':
                System.out.print(a*b);
                break;
            case '/':
                if(b==0){
                    System.out.print("Infinity");
                    return;
                }
                System.out.print(a/b);
                break;
            default:
                break;
        }


    }
}

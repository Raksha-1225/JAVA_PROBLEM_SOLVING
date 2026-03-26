import java.util.Scanner;
public class GradeSystem {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        char c=sc.next().charAt(0);
        switch(c){
            case 'A':
                System.out.print("Excellent");
                break;
            case 'B':
                System.out.print("Good");
                break;
            case 'C':
                System.out.print("Average");
                break;
            case 'D':
                System.out.print("Can do Better");
                break;
            default:
                break;
        }
    }
    
}

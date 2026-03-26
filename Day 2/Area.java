import java.util.Scanner;
public class Area {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int b=sc.nextInt();
        if(l<0||b<0){
            System.out.print("Invalid input");
            return;
        }
        System.out.println("Perimeter: "+(2*(l+b)));
        System.out.print("Area: "+(l*b));
    }
}

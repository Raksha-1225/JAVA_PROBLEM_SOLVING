import java.util.Scanner;
public class Share {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int tr=sc.nextInt();//total no of coins
        int x=sc.nextInt();//bens share percentage
        int y=sc.nextInt();//blacks share percentage
        int ben=tr*x/100;
        tr=tr-ben;
        int black=tr*y/100;
        tr=tr-black;
        int rem=tr/3;
        int r=tr%3;
        System.out.println("Ben's share: "+ben+" coins");
        System.out.println("Black's share: "+black+" coins");
        System.out.println("Pirate,s share: "+rem+" coins");
        System.out.println("Thrown in the sea: "+r+" coins");

    }
    
}

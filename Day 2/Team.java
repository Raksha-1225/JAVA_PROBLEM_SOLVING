import java.util.Scanner;
public class Team {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int t=sc.nextInt();
        System.out.print("No of members in each team: "+(m/t)+"--No of members left out: "+(m%t));
    }
    
}

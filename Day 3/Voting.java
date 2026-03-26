
import java.util.Scanner;
public class Voting {
    public static void voteEligibility(int a,long ad){
        if(a>=18){
            int ct=0;
            long n=ad;
            while(n!=0){
                ct++;
                n=n/10;
            }
            if(ct==8){
                System.out.print("Eligible to vote");
            }
            else{
                System.out.print("Not eligible to vote");
            }
        }
        else{
            System.out.print("Not eligible to vote");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        long ad_no=sc.nextLong();
        voteEligibility(age,ad_no);
    }
    
}

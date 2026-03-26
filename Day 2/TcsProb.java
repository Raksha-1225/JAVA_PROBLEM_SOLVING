import java.util.Scanner;
public class TcsProb {
    public static void NotesCount(int amt){
        int twoThou=amt/2000;
        amt=amt%2000;
        int fiveHun=amt/500;
        amt=amt%500;
        int twoHun=amt/200;
        amt=amt%200;
        int hun=amt/100;
        System.out.println("No of 2000 notes: "+twoThou);
        System.out.println("No of 500 notes: "+fiveHun);
        System.out.println("No of 200 notes: "+twoHun);
        System.out.println("No of 100 notes: "+hun);

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int amt=sc.nextInt();
        NotesCount(amt);

    }
}

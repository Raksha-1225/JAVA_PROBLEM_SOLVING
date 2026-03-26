import java.util.Scanner;
public class StringSubsequence {
    public static void subsequence(String s,int index,String temp){
        if(index==s.length()){
            System.out.print(temp+" ");
            return;
        }
        subsequence(s,index+1,temp+s.charAt(index));
        subsequence(s,index+1,temp);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        subsequence(s,0,"");

    }
    
}

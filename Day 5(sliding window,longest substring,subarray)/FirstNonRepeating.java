import java.util.Scanner;
public class FirstNonRepeating {

    public static int check(String s){
        int f[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            f[ch-'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(f[s.charAt(i)-'a']==1){
                return i;
    
    }
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(check(s));
    }
    
}

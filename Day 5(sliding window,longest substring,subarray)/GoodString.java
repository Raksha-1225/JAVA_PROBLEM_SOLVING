import java.util.Scanner;
public class GoodString {
    public static boolean goodStr(String s){
        int vc=0;
        int cc=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                vc++;
                cc=0;
            }
            else if(c=='?'){
                vc++;
                cc++;
            }
            else{
                cc++;
                vc=0;
            }
            if(vc>=3||cc>=5){
                return false;
            }
        }
        return true;
    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        if(goodStr(s)){
            System.out.print("Good String");
        }
        else{
            System.out.print("Bad String");
        }
    }
}

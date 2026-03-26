import java.util.Scanner;
public class AutobiographicalNumber {
    public static boolean check(String s){
        int f[]=new int[10];
        for(int i=0;i<s.length();i++){
            f[s.charAt(i)-'0']++;
        }
        for(int i=0;i<s.length();i++){
            if(f[i]==(s.charAt(i)-'0')){
                continue;
            }
            return false;
        }
        return true;

        }
    
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        if(check(s)){
            System.out.print("Autobiographical Number");
        }
        else{
            System.out.print("Not a Autobiographical Number");
        }
    }
    
}

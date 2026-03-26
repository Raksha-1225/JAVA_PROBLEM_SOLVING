import java.util.Scanner;
public class StringRotate {
    public static boolean strRotate(String s1,String s2){
        String s3=s1+s1;
        if(s3.contains(s2)){
            return true;
        }
        return false;
        /*if(s1.length()!=s2.length()){
            return false;
        }
        for(int i=0;i<s1.length();i++){
            String s3=s1.substring(i)+s1.substring(0,i);
            if(s3.equals(s2)){
                return true;
            }
        }
        return false;*/
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        System.out.print(strRotate(s1,s2));

    }
    
}

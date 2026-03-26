import java.util.*;
public class ReverseVowels {

    public static boolean isVowel(char c){
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
            return true;

        }
        return false;
    }
    public static String revVowel(String s){
        char[] ch=s.toCharArray();
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right&&!isVowel(ch[left])){
                left++;
            }while(left<right&&!isVowel(ch[right])){
                right--;
            }
            char t=ch[left];
            ch[left]=ch[right];
            ch[right]=t;
            left++;
            right--;

        }
        return new String(ch);


        

    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(revVowel(s));
    }
    
}

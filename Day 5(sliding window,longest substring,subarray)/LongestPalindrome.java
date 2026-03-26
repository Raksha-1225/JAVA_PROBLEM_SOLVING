import java.util.Scanner;
public class LongestPalindrome {
    public static String longestPalindromeSubstring(String str){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            sb.append("#").append(str.charAt(i));
        }
        sb.append("#");
        String s1=sb.toString();
        int p[]=new int[s1.length()];
        int start=0;
        int center=0;
        int max=0;
        for(int i=0;i<s1.length();i++){
            int left=i-1;
            int right=i+1;
            while(left>=0&&right<s1.length()&&s1.charAt(left)==s1.charAt(right)){
                p[i]++;
                left--;
                right++;
            }
            if(p[i]>max){
                max=p[i];
                center=i;
            }
            start=(center-max)/2;

        }
        return str.substring(start,start+max);

    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String res=longestPalindromeSubstring(s);
        System.out.print(res);
    }
    
}

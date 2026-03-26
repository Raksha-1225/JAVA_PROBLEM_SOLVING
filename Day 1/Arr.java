import java.util.Scanner;
import java.util.Random;
public class Arr {
    public static void main(String args[]){
        Random r=new Random();
        String a[]={"Harry","Ron","Hermoine","Draco","Neville"};
        System.out.println(a[r.nextInt(a.length)]);
        int b[]={1,2,3,4,5};
        System.out.println(b[r.nextInt(b.length)]);
        char c[]={'a','d','D','e'};
        System.out.println(c[r.nextInt(c.length)]);
        

    }
}

public class Methods {
    static void sum1(int a,int b){
           System.out.println(a+b);
    }
    static void sum2(){
            int c=10;
            int d=20;
            System.out.println(c+d);
    }
    static int sum3(int a,int b){
        return a+b;

    }
    static int sum4(){
        int p=10;
        int q=20;
        return p+q;

    }
    public static void main(String args[]){
        sum1(10,20);
        sum2();
        System.out.println(sum3(10,20));
        System.out.println(sum4());

    }
}

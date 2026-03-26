public class Multiply {

    static int multiply(int a, int b){
        int result = 0;

        while(b > 0){

            if((b & 1) == 1)
                result = result + a;

            a = a << 1;
            b = b >> 1;
        }

        return result;
    }

    public static void main(String args[]){
        System.out.println(multiply(100,3));
    }
}
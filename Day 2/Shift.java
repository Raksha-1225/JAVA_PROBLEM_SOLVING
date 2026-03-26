class Shift{
    public static void main(String args[]){
        System.out.println(73>>2);
        System.out.println(73<<2);
        System.out.println(45>>4);
        System.out.println(45<<4);
        int a=3;
        int b=4;
        int c=a++ + b-- - ++a + --b;
        System.out.print(c);

    }
}
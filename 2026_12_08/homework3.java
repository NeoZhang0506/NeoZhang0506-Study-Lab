public class homework3 {
    public static void main(String[] args){
        byte b1 = 10;
        byte b2 = 20;
        byte b3 = (byte) (b1 + b2);
        System.out.println("b1 + b2 = " + b3);

        short s1 = 1000;
        short s2 = 2000;
        short s3 = (short) (s1 + s2);
        System.out.println("s1 +　s2 = " + s3);

        char c1 = 'a';
        int num = 5;
        char letter = (char) (c1 + num);
        System.out.println("c1 + num = " + letter);

        int i1 = 5;
        int i2 = 2;
        double result = (double) (i1 / i2);
        System.out.println("i1 / i2 = " + result);
    }
}

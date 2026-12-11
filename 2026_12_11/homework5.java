import java.util.Scanner;

public class homework5 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        char c = input.next().charAt(0);

        if(c <= '9' && c >= '0')
            System.out.print("它是数字");
        else if((c >= 'a' && c <= 'z') || (c >'A' && c < 'Z'))
            System.out.print("它是字母");
        else
            System.out.print("它是其他字符");
    }
}

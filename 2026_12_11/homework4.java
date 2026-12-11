import java.util.Scanner;

public class homework4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("请输入一个整数: ");
        int num = input.nextInt();

        if(num % 5 == 0)
            System.out.print(num + "是5的倍数");
        else
            System.out.print(num + "不是5的倍数");

        input.close();
    }
}

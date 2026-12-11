import java.util.Scanner;

public class homework2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入价格：");
        double price = scanner.nextDouble();

        System.out.print("请输入数量：");
        int amount = scanner.nextInt();

        double total = price * amount;
        System.out.println("顾客需要支付的金额是：" + total);
        scanner.close();
    }
}

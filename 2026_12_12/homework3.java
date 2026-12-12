import java.util.Scanner;

public class homework3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入您的姓名: ");
        String name = scanner.nextLine();

        System.out.print("请输入性别（男/女）:");
        char gender = scanner.next().charAt(0);

        System.out.println("尊敬的" + name + (gender == '男' ? "先生":"女士") + "，您好！");

        scanner.close();

    }
}

import java.util.Scanner;

public class homework1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        // 输入年份
        System.out.print("请输入年份(yyyy):");
        int year = input.nextInt();
        // 输入月份
        System.out.print("请输入月份(MM):");
        int month = input.nextInt();
        // 输入日期
        System.out.print("请输入日期(dd):");
        int day = input.nextInt();
        // 关闭input对象
        input.close();

        // 拼接日期字符串
        String formattedDate = year + "-" + month + "-" + day;

        System.out.println("日期格式为: " + formattedDate);
    }
}

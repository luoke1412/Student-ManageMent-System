import java.util.Scanner;

/**
 * 程序入口类 - 包含main方法和主菜单循环
 * 涉及技术：while循环控制主菜单、switch分支调用各功能模块
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        System.out.println("====================================");
        System.out.println("      欢迎使用学生管理系统");
        System.out.println("====================================");

        // 主菜单循环
        while (true) {
            System.out.println("\n========== 主菜单 ==========");
            System.out.println("1. 添加学生信息");
            System.out.println("2. 删除学生信息");
            System.out.println("3. 修改学生信息");
            System.out.println("4. 查询学生信息");
            System.out.println("5. 显示所有学生");
            System.out.println("6. 成绩统计");
            System.out.println("7. 成绩排序");
            System.out.println("0. 退出系统");
            System.out.println("============================");
            System.out.print("请选择(0-7): ");

            String input = sc.nextLine().trim();

            // switch分支处理菜单选择
            switch (input) {
                case "1":
                    manager.addStudent(sc);
                    break;
                case "2":
                    manager.deleteStudent(sc);
                    break;
                case "3":
                    manager.updateStudent(sc);
                    break;
                case "4":
                    manager.queryStudent(sc);
                    break;
                case "5":
                    manager.showAll();
                    break;
                case "6":
                    manager.statistics();
                    break;
                case "7":
                    manager.sort(sc);
                    break;
                case "0":
                    System.out.println("\n感谢使用，再见！");
                    sc.close();
                    return;    // 退出程序
                default:
                    System.out.println("输入错误，请重新选择！");
            }
        }
    }
}

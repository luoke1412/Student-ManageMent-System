import java.util.Scanner;

/**
 * 学生管理系统核心类 - 封装所有业务逻辑方法
 * 使用数组存储学生数据，提供增删改查、统计、排序等功能
 */
public class StudentManager {
    private Student[] students;   // 学生数组
    private int count;            // 当前学生数量
    private static final int CAPACITY = 100;  // 数组最大容量

    /** 构造方法：初始化学生数组 */
    public StudentManager() {
        students = new Student[CAPACITY];
        count = 0;
    }

    // ==================== 1. 添加学生 ====================

    /**
     * 添加学生信息
     * 涉及技术：条件语句（校验输入）、数组赋值、对象创建
     */
    public void addStudent(Scanner sc) {
        // 判断数组是否已满
        if (count >= CAPACITY) {
            System.out.println("学生数量已满，无法添加！");
            return;
        }

        System.out.println("\n=== 添加学生 ===");

        // 输入学号并校验
        String id;
        while (true) {
            System.out.print("请输入学号: ");
            id = sc.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("学号不能为空，请重新输入！");
                continue;
            }
            if (findById(id) != -1) {
                System.out.println("学号已存在，请重新输入！");
                continue;
            }
            break;
        }

        // 输入姓名并校验
        String name;
        while (true) {
            System.out.print("请输入姓名: ");
            name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("姓名不能为空，请重新输入！");
                continue;
            }
            break;
        }

        // 输入性别（数字选择，避免编码问题）
        int genderChoice = readInt(sc, "请选择性别(1-男 2-女): ", 1, 2);
        String gender = (genderChoice == 1) ? "男" : "女";

        // 输入年龄并校验
        int age = readInt(sc, "请输入年龄: ", 1, 150);

        // 输入Java成绩并校验
        double javaScore = readDouble(sc, "请输入Java成绩: ", 0, 100);

        // 输入数学成绩并校验
        double mathScore = readDouble(sc, "请输入数学成绩: ", 0, 100);

        // 选择学生类型
        int type = readInt(sc, "请选择学生类型(1-本科生 2-研究生): ", 1, 2);

        if (type == 1) {
            String major = chooseMajor(sc);
            students[count] = new Undergraduate(id, name, gender, age,
                    javaScore, mathScore, major);
        } else {
            String direction = chooseDirection(sc);
            students[count] = new Graduate(id, name, gender, age,
                    javaScore, mathScore, direction);
        }

        count++;
        System.out.println("添加成功！");
    }

    // ==================== 2. 删除学生 ====================

    /**
     * 删除学生信息
     * 涉及技术：for循环遍历数组、数组元素前移
     */
    public void deleteStudent(Scanner sc) {
        if (count == 0) {
            System.out.println("\n暂无学生信息，无法删除！");
            return;
        }

        System.out.println("\n=== 删除学生 ===");
        System.out.print("请输入要删除的学号: ");
        String id = sc.nextLine().trim();

        int index = findById(id);
        if (index == -1) {
            System.out.println("学号不存在！");
            return;
        }

        // 显示待删除学生信息
        System.out.println("待删除学生信息:");
        printSingleStudent(students[index]);

        // 二次确认
        System.out.print("确认删除?(y/n): ");
        String confirm = sc.nextLine().trim();
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("已取消删除。");
            return;
        }

        // 将后续元素前移
        for (int i = index; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
        students[count - 1] = null;  // 末尾置空
        count--;
        System.out.println("删除成功！");
    }

    // ==================== 3. 修改学生 ====================

    /**
     * 修改学生信息
     * 涉及技术：数组遍历、条件语句（跳过空输入）、setter方法调用
     */
    public void updateStudent(Scanner sc) {
        if (count == 0) {
            System.out.println("\n暂无学生信息，无法修改！");
            return;
        }

        System.out.println("\n=== 修改学生 ===");
        System.out.print("请输入要修改的学号: ");
        String id = sc.nextLine().trim();

        int index = findById(id);
        if (index == -1) {
            System.out.println("学号不存在！");
            return;
        }

        Student stu = students[index];

        // 显示当前信息
        System.out.println("当前信息:");
        printSingleStudent(stu);

        // 逐项修改，输入为空则保留原值
        System.out.println("请输入新值(直接回车跳过该项):");

        System.out.print("请输入新姓名: ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) {
            stu.setName(newName);
        }

        System.out.print("请输入新性别(1-男 2-女，回车跳过): ");
        String newGenderStr = sc.nextLine().trim();
        if (!newGenderStr.isEmpty()) {
            if (newGenderStr.equals("1")) {
                stu.setGender("男");
            } else if (newGenderStr.equals("2")) {
                stu.setGender("女");
            } else {
                System.out.println("性别输入无效(1或2)，保留原值。");
            }
        }

        System.out.print("请输入新年龄: ");
        String ageStr = sc.nextLine().trim();
        if (!ageStr.isEmpty()) {
            try {
                int newAge = Integer.parseInt(ageStr);
                if (newAge >= 1 && newAge <= 150) {
                    stu.setAge(newAge);
                } else {
                    System.out.println("年龄范围无效(1-150)，保留原值。");
                }
            } catch (NumberFormatException e) {
                System.out.println("年龄格式错误，保留原值。");
            }
        }

        System.out.print("请输入新Java成绩: ");
        String javaStr = sc.nextLine().trim();
        if (!javaStr.isEmpty()) {
            try {
                double newJava = Double.parseDouble(javaStr);
                if (newJava >= 0 && newJava <= 100) {
                    stu.setJavaScore(newJava);
                } else {
                    System.out.println("成绩范围无效(0-100)，保留原值。");
                }
            } catch (NumberFormatException e) {
                System.out.println("成绩格式错误，保留原值。");
            }
        }

        System.out.print("请输入新数学成绩: ");
        String mathStr = sc.nextLine().trim();
        if (!mathStr.isEmpty()) {
            try {
                double newMath = Double.parseDouble(mathStr);
                if (newMath >= 0 && newMath <= 100) {
                    stu.setMathScore(newMath);
                } else {
                    System.out.println("成绩范围无效(0-100)，保留原值。");
                }
            } catch (NumberFormatException e) {
                System.out.println("成绩格式错误，保留原值。");
            }
        }

        System.out.println("修改成功！");
    }

    // ==================== 4. 查询学生 ====================

    /**
     * 查询学生信息
     * 涉及技术：二级菜单分支、字符串比较、for循环遍历
     */
    public void queryStudent(Scanner sc) {
        if (count == 0) {
            System.out.println("\n暂无学生信息！");
            return;
        }

        System.out.println("\n=== 查询学生 ===");
        System.out.println("1. 按学号查询");
        System.out.println("2. 按姓名查询");
        int choice = readInt(sc, "请选择(1-2): ", 1, 2);

        if (choice == 1) {
            // 按学号精确查询
            System.out.print("请输入学号: ");
            String id = sc.nextLine().trim();
            int index = findById(id);
            if (index == -1) {
                System.out.println("未找到匹配的学生！");
            } else {
                System.out.println("\n查询结果:");
                printSingleStudent(students[index]);
            }
        } else {
            // 按姓名模糊查询
            System.out.print("请输入姓名关键字: ");
            String keyword = sc.nextLine().trim();
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (students[i].getName().contains(keyword)) {
                    if (!found) {
                        System.out.println("\n查询结果:");
                        found = true;
                    }
                    printSingleStudent(students[i]);
                }
            }
            if (!found) {
                System.out.println("未找到匹配的学生！");
            }
        }
    }

    // ==================== 5. 显示所有学生 ====================

    /**
     * 显示所有学生信息（表格形式）
     * 涉及技术：for循环遍历数组、printf格式化输出
     */
    public void showAll() {
        if (count == 0) {
            System.out.println("\n暂无学生信息！");
            return;
        }

        System.out.println("\n=== 学生列表(共" + count + "人) ===");

        // 打印表头
        System.out.printf("%-4s %-8s %-8s %-4s %-4s %-6s %-20s %-8s %-8s %-8s\n",
                "编号", "学号", "姓名", "性别", "年龄", "类型",
                "专业/方向", "Java", "数学", "平均分");
        System.out.println("--------------------------------------------------------------------------------");

        // 打印每个学生
        for (int i = 0; i < count; i++) {
            Student s = students[i];
            System.out.printf("%-4d %-8s %-8s %-4s %-4d %-6s %-20s %-8.1f %-8.1f %-8.2f\n",
                    i + 1,
                    s.getId(),
                    s.getName(),
                    s.getGender(),
                    s.getAge(),
                    s.getType(),
                    s.getExtraInfo(),
                    s.getJavaScore(),
                    s.getMathScore(),
                    s.calcAvg());
        }
    }

    // ==================== 6. 成绩统计 ====================

    /**
     * 统计成绩（最高分、最低分、平均分）
     * 涉及技术：for循环遍历、累加求和、比较大小
     */
    public void statistics() {
        if (count == 0) {
            System.out.println("\n暂无学生信息，无法统计！");
            return;
        }

        // 初始化：第一个学生的成绩作为初始值
        double javaMax = students[0].getJavaScore();
        double javaMin = students[0].getJavaScore();
        double javaSum = 0;

        double mathMax = students[0].getMathScore();
        double mathMin = students[0].getMathScore();
        double mathSum = 0;

        double avgMax = students[0].calcAvg();
        double avgMin = students[0].calcAvg();
        double avgSum = 0;

        // 遍历统计
        for (int i = 0; i < count; i++) {
            Student s = students[i];

            // Java成绩统计
            if (s.getJavaScore() > javaMax) javaMax = s.getJavaScore();
            if (s.getJavaScore() < javaMin) javaMin = s.getJavaScore();
            javaSum += s.getJavaScore();

            // 数学成绩统计
            if (s.getMathScore() > mathMax) mathMax = s.getMathScore();
            if (s.getMathScore() < mathMin) mathMin = s.getMathScore();
            mathSum += s.getMathScore();

            // 总平均分统计
            double avg = s.calcAvg();
            if (avg > avgMax) avgMax = avg;
            if (avg < avgMin) avgMin = avg;
            avgSum += avg;
        }

        double javaMean = javaSum / count;
        double mathMean = mathSum / count;
        double allMean = avgSum / count;

        System.out.println("\n=== 成绩统计 ===");
        System.out.println("Java 成绩:");
        System.out.printf("  最高分: %.1f  最低分: %.1f  平均分: %.2f\n", javaMax, javaMin, javaMean);
        System.out.println("数学 成绩:");
        System.out.printf("  最高分: %.1f  最低分: %.1f  平均分: %.2f\n", mathMax, mathMin, mathMean);
        System.out.println("总平均分:");
        System.out.printf("  最高分: %.2f  最低分: %.2f  全班平均: %.2f\n", avgMax, avgMin, allMean);
    }

    // ==================== 7. 成绩排序 ====================

    /**
     * 成绩排序（冒泡排序）
     * 涉及技术：嵌套循环（冒泡排序）、数组元素交换
     */
    public void sort(Scanner sc) {
        if (count == 0) {
            System.out.println("\n暂无学生信息，无法排序！");
            return;
        }

        System.out.println("\n=== 成绩排序 ===");
        System.out.println("1. 按总平均分降序");
        System.out.println("2. 按总平均分升序");
        System.out.println("3. 按学号排序");
        int choice = readInt(sc, "请选择(1-3): ", 1, 3);

        // 冒泡排序
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1 - i; j++) {
                boolean needSwap = false;

                switch (choice) {
                    case 1:  // 按平均分降序
                        if (students[j].calcAvg() < students[j + 1].calcAvg()) {
                            needSwap = true;
                        }
                        break;
                    case 2:  // 按平均分升序
                        if (students[j].calcAvg() > students[j + 1].calcAvg()) {
                            needSwap = true;
                        }
                        break;
                    case 3:  // 按学号排序（字符串自然顺序）
                        if (students[j].getId().compareTo(students[j + 1].getId()) > 0) {
                            needSwap = true;
                        }
                        break;
                }

                // 交换元素
                if (needSwap) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        // 排序后展示结果
        System.out.println("\n排序结果:");
        System.out.printf("%-4s %-8s %-8s %-8s\n", "排名", "学号", "姓名", "平均分");
        System.out.println("-----------------------------");
        for (int i = 0; i < count; i++) {
            Student s = students[i];
            System.out.printf("%-4d %-8s %-8s %-8.2f\n",
                    i + 1, s.getId(), s.getName(), s.calcAvg());
        }
        System.out.println("\n提示：排序结果已生效，可通过"显示所有学生"查看排序后的列表。");
    }

    // ==================== 辅助方法 ====================

    /**
     * 按学号查找，返回数组索引，未找到返回 -1
     * 涉及技术：for循环、字符串equals比较
     */
    private int findById(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    /** 打印单个学生的详细信息 */
    private void printSingleStudent(Student s) {
        System.out.printf("  学号: %s  姓名: %s  性别: %s  年龄: %d  类型: %s\n",
                s.getId(), s.getName(), s.getGender(), s.getAge(), s.getType());
        if (!s.getExtraInfo().isEmpty()) {
            String label = s instanceof Undergraduate ? "专业" : "研究方向";
            System.out.printf("  %s: %s\n", label, s.getExtraInfo());
        }
        System.out.printf("  Java: %.1f  数学: %.1f  平均分: %.2f\n",
                s.getJavaScore(), s.getMathScore(), s.calcAvg());
    }

    /**
     * 读取整数输入并校验范围
     * 涉及技术：do-while循环、try-catch异常处理
     */
    private int readInt(Scanner sc, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(sc.nextLine().trim());
                if (value < min || value > max) {
                    System.out.printf("请输入%d-%d之间的数字！\n", min, max);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("输入格式错误，请输入数字！");
            }
        }
        return value;
    }

    /**
     * 读取浮点数输入并校验范围
     * 涉及技术：do-while循环、try-catch异常处理
     */
    private double readDouble(Scanner sc, String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(sc.nextLine().trim());
                if (value < min || value > max) {
                    System.out.printf("请输入%.0f-%.0f之间的数字！\n", min, max);
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("输入格式错误，请输入数字！");
            }
        }
        return value;
    }

    /**
     * 选择专业（数字选择，避免编码问题）
     */
    private String chooseMajor(Scanner sc) {
        String[] majors = {
            "计算机科学与技术", "软件工程", "信息与通信工程",
            "数据科学与大数据技术", "人工智能", "网络工程",
            "信息安全", "物联网工程"
        };
        System.out.println("请选择专业:");
        for (int i = 0; i < majors.length; i++) {
            System.out.printf("  %d-%s\n", i + 1, majors[i]);
        }
        int choice = readInt(sc, "请输入序号(1-" + majors.length + "): ", 1, majors.length);
        return majors[choice - 1];
    }

    /**
     * 选择研究方向（数字选择，避免编码问题）
     */
    private String chooseDirection(Scanner sc) {
        String[] directions = {
            "人工智能", "机器学习", "数据挖掘", "计算机网络",
            "软件工程", "数据库技术", "计算机图形学", "网络安全"
        };
        System.out.println("请选择研究方向:");
        for (int i = 0; i < directions.length; i++) {
            System.out.printf("  %d-%s\n", i + 1, directions[i]);
        }
        int choice = readInt(sc, "请输入序号(1-" + directions.length + "): ", 1, directions.length);
        return directions[choice - 1];
    }
}

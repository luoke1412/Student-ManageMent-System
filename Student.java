/**
 * 学生基类 - 封装学生通用属性
 * 体现封装特性：所有属性私有，通过 getter/setter 访问
 */
public class Student {
    private String id;            // 学号
    private String name;          // 姓名
    private String gender;        // 性别
    private int age;              // 年龄
    private double javaScore;     // Java成绩
    private double mathScore;     // 数学成绩

    /** 无参构造 */
    public Student() {
    }

    /** 全参构造 */
    public Student(String id, String name, String gender, int age,
                   double javaScore, double mathScore) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.javaScore = javaScore;
        this.mathScore = mathScore;
    }

    /** 计算两科平均分 */
    public double calcAvg() {
        return (javaScore + mathScore) / 2.0;
    }

    // ========== getter / setter ==========

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getJavaScore() {
        return javaScore;
    }

    public void setJavaScore(double javaScore) {
        this.javaScore = javaScore;
    }

    public double getMathScore() {
        return mathScore;
    }

    public void setMathScore(double mathScore) {
        this.mathScore = mathScore;
    }

    /** 返回学生类型描述，子类可重写 */
    public String getType() {
        return "学生";
    }

    /** 返回额外信息描述，子类可重写 */
    public String getExtraInfo() {
        return "";
    }
}

/**
 * 本科生子类 - 继承 Student，新增专业字段
 * 体现继承特性：复用父类所有属性和方法
 */
public class Undergraduate extends Student {
    private String major;  // 专业

    /** 无参构造 */
    public Undergraduate() {
        super();
    }

    /** 全参构造 */
    public Undergraduate(String id, String name, String gender, int age,
                         double javaScore, double mathScore, String major) {
        super(id, name, gender, age, javaScore, mathScore);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    /** 重写：返回学生类型 */
    @Override
    public String getType() {
        return "本科生";
    }

    /** 重写：返回额外信息 */
    @Override
    public String getExtraInfo() {
        return major;
    }
}

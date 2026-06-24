/**
 * 研究生子类 - 继承 Student，新增研究方向字段
 * 体现继承特性：复用父类所有属性和方法
 */
public class Graduate extends Student {
    private String researchDirection;  // 研究方向

    /** 无参构造 */
    public Graduate() {
        super();
    }

    /** 全参构造 */
    public Graduate(String id, String name, String gender, int age,
                    double javaScore, double mathScore, String researchDirection) {
        super(id, name, gender, age, javaScore, mathScore);
        this.researchDirection = researchDirection;
    }

    public String getResearchDirection() {
        return researchDirection;
    }

    public void setResearchDirection(String researchDirection) {
        this.researchDirection = researchDirection;
    }

    /** 重写：返回学生类型 */
    @Override
    public String getType() {
        return "研究生";
    }

    /** 重写：返回额外信息 */
    @Override
    public String getExtraInfo() {
        return researchDirection;
    }
}

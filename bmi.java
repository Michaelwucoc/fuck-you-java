import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== BMI计算器 ===");
        System.out.println("请输入您的身高和体重来计算BMI");
        System.out.println();
        
        // 获取用户输入 - 体重（公斤）
        System.out.print("请输入您的体重（公斤）: ");
        double weight = scanner.nextDouble();
        
        // 获取用户输入 - 身高（米）
        System.out.print("请输入您的身高（米）: ");
        double height = scanner.nextDouble();
        
        // 计算BMI
        double bmi = weight / (height * height);
        
        // 确定BMI分类
        String category = getBMICategory(bmi);
        
        // 显示结果
        System.out.println();
        System.out.println("=== 计算结果 ===");
        System.out.printf("您的BMI值: %.2f%n", bmi);
        System.out.printf("体重分类: %s%n", category);
        
        // 显示BMI标准定义
        displayBMICategories();
        
        scanner.close();
    }
    
    /**
     * 根据BMI值确定体重分类
     * @param bmi BMI值
     * @return 体重分类字符串
     */
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "体重不足 (Underweight)";
        } else if (bmi < 25.0) {
            return "正常体重 (Normal weight)";
        } else if (bmi < 30.0) {
            return "超重 (Overweight)";
        } else if (bmi < 35.0) {
            return "肥胖 I级 (Obesity Class 1)";
        } else if (bmi < 40.0) {
            return "肥胖 II级 (Obesity Class 2)";
        } else {
            return "肥胖 III级 (Obesity Class 3)";
        }
    }
    
    /**
     * 显示BMI标准分类定义
     */
    public static void displayBMICategories() {
        System.out.println();
        System.out.println("=== BMI标准分类定义 (WHO/CDC标准) ===");
        System.out.println("体重不足 (Underweight): BMI < 18.5");
        System.out.println("正常体重 (Normal weight): BMI 18.5 - 24.9");
        System.out.println("超重 (Overweight): BMI 25.0 - 29.9");
        System.out.println("肥胖 I级 (Obesity Class 1): BMI 30.0 - 34.9");
        System.out.println("肥胖 II级 (Obesity Class 2): BMI 35.0 - 39.9");
        System.out.println("肥胖 III级 (Obesity Class 3): BMI ≥ 40.0");
        System.out.println();
        System.out.println("注意: BMI仅作为筛查工具，不能单独用于诊断健康问题。");
        System.out.println("如需准确的健康评估，请咨询医疗专业人士。");
    }
}
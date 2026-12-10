package mis.javafxbmi;

/**
 * 加強版的 BMI 類別（適用 18 歲以上成人）
 * 增加：性別、腰圍、健康體重範圍、飲食建議、完整報告
 */
public class BMIPro {

    private double height;      // 身高 (公分)
    private double weight;      // 體重 (公斤)
    private double waist;       // 腰圍 (公分)
    private boolean male;       // true: 男性, false: 女性
    private boolean vegetarian; // true: 素食, false: 葷食

    public BMIPro(double height, double weight, double waist, boolean male, boolean vegetarian) {
        this.height = height;
        this.weight = weight;
        this.waist = waist;
        this.male = male;
        this.vegetarian = vegetarian;
    }

    // BMI = 體重(公斤) / 身高(公尺)的平方
    public double getBmi() {
        return weight / Math.pow(height / 100, 2);
    }

    // 體重等級 (成人的 BMI 標準，男女相同)
    public String suggest() {
        double bmi = getBmi();
        if (bmi < 18.5) {
            return "體重過輕";
        } else if (bmi < 24) {
            return "健康體重";
        } else if (bmi < 27) {
            return "體重過重";
        } else {
            return "肥胖";
        }
    }

    // 健康體重的下限 (BMI 18.5) 與上限 (BMI 24)
    public double getMinWeight() {
        return 18.5 * Math.pow(height / 100, 2);
    }

    public double getMaxWeight() {
        return 24 * Math.pow(height / 100, 2);
    }

    // 腰圍標準 (男女不同): 男性 90 公分, 女性 80 公分
    public int getWaistLimit() {
        if (male) {
            return 90;
        } else {
            return 80;
        }
    }

    // 腰圍是否過大
    public boolean isWaistOver() {
        return waist >= getWaistLimit();
    }

    // 飲食建議: 依照體重等級，再加上葷素的蛋白質來源
    public String getDietAdvice() {
        String advice;
        double bmi = getBmi();
        if (bmi < 18.5) {
            advice = "1. 三餐定時，兩餐之間可加點心\n"
                   + "2. 多選堅果、牛奶等營養密度高的食物\n";
        } else if (bmi < 24) {
            advice = "1. 維持均衡飲食，三餐定時定量\n"
                   + "2. 多吃蔬菜、水果和全穀類\n";
        } else if (bmi < 27) {
            advice = "1. 以水代替含糖飲料，少吃油炸食物\n"
                   + "2. 先吃蔬菜，主食減少一些\n";
        } else {
            advice = "1. 少吃高油、高糖食物，不要過度節食\n"
                   + "2. 建議請醫師或營養師協助訂定計畫\n";
        }
        if (vegetarian) {
            advice += "3. 蛋白質來源：豆腐、豆漿、毛豆";
        } else {
            advice += "3. 蛋白質來源：魚、蛋、豆類、去皮雞肉";
        }
        return advice;
    }

    // 完整報告，給 TextArea 和提示視窗使用
    public String getReport() {
        String gender = male ? "男性" : "女性";
        String waistResult = isWaistOver() ? "超過標準" : "正常";
        return String.format("性別：%s\n", gender)
                + String.format("BMI：%.1f（%s）\n", getBmi(), suggest())
                + String.format("健康體重範圍：%.1f ～ %.1f 公斤\n", getMinWeight(), getMaxWeight())
                + String.format("腰圍：%.1f 公分（%s，%s應小於 %d 公分）\n",
                        waist, waistResult, gender, getWaistLimit())
                + "\n【飲食建議】\n" + getDietAdvice();
    }
}

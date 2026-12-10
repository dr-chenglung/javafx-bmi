package mis.javafxbmi;
// 匯入會用到的 JavaFX 類別
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
public class AppBMI2 extends Application {
    // 建立一個 BMI 物件，負責計算 BMI 和判斷體重等級
    private BMI bmi = new BMI();
    @Override
    public void start(Stage stage) {
        // 畫面的部分和版本一相同：GridPane、元件、放進格子
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        Label weightLabel = new Label("Weight (kg):");
        TextField weightField = new TextField();
        Label heightLabel = new Label("Height (cm):");
        TextField heightField = new TextField();
        Button calcButton = new Button("Calculate BMI");
        Label resultLabel = new Label();
        grid.add(weightLabel, 0, 0);
        grid.add(weightField, 1, 0);
        grid.add(heightLabel, 0, 1);
        grid.add(heightField, 1, 1);
        grid.add(calcButton, 1, 2);
        grid.add(resultLabel, 1, 3);
        // 按鈕事件：計算交給 BMI 物件，輸入錯誤時由 catch 處理
        calcButton.setOnAction(e -> {
            try {
                // 1. 讀取輸入 (BMI 類別的身高、體重是整數)
                int w = Integer.parseInt(weightField.getText());
                int h = Integer.parseInt(heightField.getText());
                // 2. 把身高、體重交給 BMI 物件
                bmi.setWeight(w);
                bmi.setHeight(h);
                // 3. 向 BMI 物件拿結果，顯示在畫面上
                resultLabel.setText(String.format("BMI: %.2f %s", bmi.getBmi(), bmi.suggest()));
                // 在 Output 視窗印出完整資訊，方便檢查
                bmi.info();
            } catch (NumberFormatException ex) {
                // 輸入的不是整數 (例如空白、文字或 170.5)
                resultLabel.setText("請輸入整數！");
            }
        });
        stage.setScene(new Scene(grid, 350, 200));
        stage.setTitle("BMI Calculator");
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}

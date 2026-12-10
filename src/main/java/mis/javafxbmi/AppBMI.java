package mis.javafxbmi;
// 匯入會用到的 JavaFX 類別
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
// JavaFX 程式要繼承 Application
public class AppBMI extends Application {
    // 程式啟動後會自動執行 start()，stage 就是視窗本身
    @Override
    public void start(Stage stage) {
        // 1. 建立 GridPane 容器：像表格一樣，用 (欄, 列) 放元件
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20)); // 容器四周留白 20
        grid.setHgap(10);                // 左右兩格的間距
        grid.setVgap(10);                // 上下兩格的間距

        // 2. 建立元件：Label 顯示文字，TextField 讓使用者輸入
        Label weightLabel = new Label("Weight (kg):");
        TextField weightField = new TextField();

        Label heightLabel = new Label("Height (cm):");
        TextField heightField = new TextField();

        Button calcButton = new Button("Calculate BMI");
        Label resultLabel = new Label(); // 先空白，計算後才顯示結果

        // 3. 把元件放進 GridPane：add(元件, 欄, 列)，從 0 開始算
        grid.add(weightLabel, 0, 0);
        grid.add(weightField, 1, 0);
        grid.add(heightLabel, 0, 1);
        grid.add(heightField, 1, 1);
        grid.add(calcButton, 1, 2);
        grid.add(resultLabel, 1, 3);

        // 4. 按鈕事件：按下按鈕時，執行 { } 裡面的程式
        calcButton.setOnAction(e -> {
            // 把輸入的文字轉成數字，身高再從公分換成公尺
            double w = Double.parseDouble(weightField.getText());
            double h = Double.parseDouble(heightField.getText()) / 100;
            double bmi = w / (h * h);
            // 顯示結果，%.2f 表示到小數第 2 位
            resultLabel.setText(String.format("BMI: %.2f", bmi));
        });
        // 5. 把 GridPane 放進 Scene (寬 350、高 200)，再放進視窗並顯示
        stage.setScene(new Scene(grid, 350, 200));
        stage.setTitle("BMI Calculator");
        stage.show();
    }
    // 程式的進入點：launch() 會建立視窗並呼叫 start()
    public static void main(String[] args) {
        launch(args);
    }
}

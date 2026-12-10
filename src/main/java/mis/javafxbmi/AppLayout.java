package mis.javafxbmi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// 版本四的版面骨架：只搭容器，先不寫按鈕事件和計算
public class AppLayout extends Application {

    @Override
    public void start(Stage stage) {
        // 1. 最外層：BorderPane，這裡只用上、左、中三區
        BorderPane root = new BorderPane();

        // 2. 上方：VBox 由上到下放「功能表」和「標題列」
        MenuBar menuBar = new MenuBar(new Menu("檔案"), new Menu("說明"));
        Label title = new Label("健康體重評估系統");
        VBox header = new VBox(4, title, new Label("BMI、腰圍與飲食建議"));
        header.setPadding(new Insets(10, 18, 0, 18));
        root.setTop(new VBox(menuBar, header));

        // 3. 左邊：GridPane 輸入區，add(元件, 欄, 列)
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(14);
        grid.setPadding(new Insets(18));
        grid.add(new Label("性別"), 0, 0);
        // 一格只能放一個元件，所以兩個 RadioButton 先放進 HBox
        grid.add(new HBox(15, new RadioButton("男性"), new RadioButton("女性")), 1, 0);
        grid.add(new Label("身高 (公分)"), 0, 1);
        grid.add(new TextField(), 1, 1);
        grid.add(new Label("體重 (公斤)"), 0, 2);
        grid.add(new TextField(), 1, 2);
        root.setLeft(grid);

        // 4. 中間：VBox 結果區，第二列再放一個 HBox
        HBox scoreBox = new HBox(18, new Label("BMI：--"), new Label("尚未計算"));
        TextArea reportArea = new TextArea();
        VBox.setVgrow(reportArea, Priority.ALWAYS); // 用掉剩下的高度
        VBox resultBox = new VBox(12, new Label("評估結果"), scoreBox, reportArea);
        resultBox.setPadding(new Insets(18));
        root.setCenter(resultBox);

        // 5. BorderPane 放進 Scene，Scene 放進視窗
        stage.setScene(new Scene(root, 720, 400));
        stage.setTitle("版面骨架");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

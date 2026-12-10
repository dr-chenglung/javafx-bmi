package mis.javafxbmi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// 用舞台劇的順序搭出畫面：演員 -> 站位 -> 布景 -> 舞台
public class AppStage extends Application {

    @Override
    public void start(Stage stage) { // stage 是 JavaFX 準備好的舞台 (視窗)
        // 1. 演員：建立元件
        Label heightLabel = new Label("身高 (公分)");
        TextField heightField = new TextField("170");
        Button calcButton = new Button("開始評估");

        // 2. 站位：把演員放進容器 root，由上到下排好
        VBox root = new VBox(10, heightLabel, heightField, calcButton);
        root.setPadding(new Insets(20));

        // 3. 布景：把容器放上 Scene (寬 300、高 160)
        Scene scene = new Scene(root, 300, 160);

        // 4. 舞台：把布景搬上 Stage，然後開演
        stage.setScene(scene);
        stage.setTitle("我的第一個舞台");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

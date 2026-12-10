package mis.javafxbmi;

// 匯入會用到的類別 (* 表示整個套件)
import java.util.Optional;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AppBMI4 extends Application {

    private Stage stage; // 主視窗，提示視窗和離開程式都會用到

    // 輸入元件：宣告在方法外面，計算和清除時都要用到
    private TextField heightField = new TextField("170");
    private TextField weightField = new TextField("65");
    private TextField waistField = new TextField("80");
    private RadioButton maleRadio = new RadioButton("男性");
    private RadioButton femaleRadio = new RadioButton("女性");
    private RadioButton meatRadio = new RadioButton("葷食");
    private RadioButton vegRadio = new RadioButton("素食");
    private CheckBox popupCheck = new CheckBox("計算後跳出結果視窗");

    // 結果元件
    private Label bmiLabel = new Label("--");
    private Label levelLabel = new Label("尚未計算");
    private TextArea reportArea = new TextArea();

    // 程式啟動後自動執行：組合整個畫面
    @Override
    public void start(Stage stage) {
        this.stage = stage;

        // --- 1. 最外層用 BorderPane: 上方標題、左邊輸入、中間結果 ---
        BorderPane root = new BorderPane();
        root.setTop(new VBox(createMenuBar(), createHeader()));
        root.setLeft(createInputPane());
        root.setCenter(createResultPane());

        // --- 2. Scene、CSS 和 Stage ---
        Scene scene = new Scene(root, 820, 590);
        scene.getStylesheets().add(getClass().getResource("/css/style4.css").toExternalForm());
        stage.setTitle("健康體重評估系統");
        stage.setScene(scene);
        // 按視窗右上角的 X 時，也要先詢問
        stage.setOnCloseRequest(e -> {
            e.consume(); // 先取消關閉，由 exitApp() 決定
            exitApp();
        });
        stage.show();
    }

    // 功能表
    private MenuBar createMenuBar() {
        MenuItem clearItem = new MenuItem("清除資料");
        clearItem.setOnAction(e -> clearAll());
        MenuItem exitItem = new MenuItem("離開");
        exitItem.setOnAction(e -> exitApp());
        Menu fileMenu = new Menu("檔案");
        fileMenu.getItems().addAll(clearItem, new SeparatorMenuItem(), exitItem);

        MenuItem standardItem = new MenuItem("判斷標準");
        standardItem.setOnAction(e -> showStandard());
        Menu helpMenu = new Menu("說明");
        helpMenu.getItems().add(standardItem);

        return new MenuBar(fileMenu, helpMenu);
    }

    // 標題列
    private VBox createHeader() {
        Label title = new Label("健康體重評估系統");
        title.setId("titleLabel");
        Label subtitle = new Label("BMI、腰圍與飲食建議（適用 18 歲以上成人）");
        subtitle.setId("subtitleLabel");
        VBox header = new VBox(4, title, subtitle);
        header.setId("header");
        return header;
    }

    // 左邊的輸入區，用 GridPane 排列
    private GridPane createInputPane() {
        // 同一個 ToggleGroup 裡的 RadioButton 只能選一個
        ToggleGroup genderGroup = new ToggleGroup();
        maleRadio.setToggleGroup(genderGroup);
        femaleRadio.setToggleGroup(genderGroup);
        maleRadio.setSelected(true);

        ToggleGroup dietGroup = new ToggleGroup();
        meatRadio.setToggleGroup(dietGroup);
        vegRadio.setToggleGroup(dietGroup);
        meatRadio.setSelected(true);

        Label inputTitle = new Label("基本資料");
        inputTitle.getStyleClass().add("card-title");

        Button calcButton = new Button("開始評估");
        calcButton.setId("calcButton");
        calcButton.setDefaultButton(true); // 按 Enter 等於按這個按鈕
        calcButton.setMaxWidth(Double.MAX_VALUE);
        calcButton.setOnAction(e -> calculate());

        Button clearButton = new Button("清除資料");
        clearButton.setId("clearButton");
        clearButton.setMaxWidth(Double.MAX_VALUE);
        clearButton.setOnAction(e -> clearAll());

        GridPane grid = new GridPane();
        grid.getStyleClass().add("card");
        grid.setHgap(10);
        grid.setVgap(14);
        grid.setPrefWidth(310);
        BorderPane.setMargin(grid, new Insets(18, 9, 18, 18));

        // 第一欄固定寬度，第二欄使用剩下的寬度
        ColumnConstraints col0 = new ColumnConstraints(90);
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col0, col1);

        grid.add(inputTitle, 0, 0, 2, 1);
        grid.add(new Label("性別"), 0, 1);
        grid.add(new HBox(15, maleRadio, femaleRadio), 1, 1);
        grid.add(new Label("身高 (公分)"), 0, 2);
        grid.add(heightField, 1, 2);
        grid.add(new Label("體重 (公斤)"), 0, 3);
        grid.add(weightField, 1, 3);
        grid.add(new Label("腰圍 (公分)"), 0, 4);
        grid.add(waistField, 1, 4);
        grid.add(new Label("飲食習慣"), 0, 5);
        grid.add(new HBox(15, meatRadio, vegRadio), 1, 5);
        grid.add(popupCheck, 0, 6, 2, 1);
        grid.add(calcButton, 0, 7, 2, 1);
        grid.add(clearButton, 0, 8, 2, 1);
        popupCheck.setSelected(true);
        return grid;
    }

    // 右邊的結果區，用 VBox 由上到下排列
    private VBox createResultPane() {
        Label resultTitle = new Label("評估結果");
        resultTitle.getStyleClass().add("card-title");

        bmiLabel.setId("bmiLabel");
        levelLabel.setId("levelLabel");
        HBox scoreBox = new HBox(18, bmiLabel, levelLabel);
        scoreBox.setAlignment(Pos.CENTER_LEFT);

        reportArea.setEditable(false); // 只能看，不能修改
        reportArea.setWrapText(true);  // 太長自動換行
        reportArea.setPromptText("請輸入左邊的資料，再按「開始評估」");
        VBox.setVgrow(reportArea, Priority.ALWAYS); // 使用剩下的高度

        Label note = new Label("本結果僅供參考，不能取代醫師或營養師的專業建議。");
        note.setId("noteLabel");

        VBox box = new VBox(12, resultTitle, scoreBox, reportArea, note);
        box.getStyleClass().add("card");
        BorderPane.setMargin(box, new Insets(18, 18, 18, 9));
        return box;
    }

    // 讀取輸入 -> 交給 BMIPro 物件 -> 顯示結果
    private void calculate() {
        double height;
        double weight;
        double waist;
        try {
            height = Double.parseDouble(heightField.getText().trim());
            weight = Double.parseDouble(weightField.getText().trim());
            waist = Double.parseDouble(waistField.getText().trim());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "輸入錯誤", "身高、體重和腰圍都必須填數字",
                    "請檢查是否有空白或文字，例如 170 或 65.5。");
            return;
        }
        // 檢查範圍 (寫成「不在範圍內」，NaN 也會被擋下)
        if (!(height >= 100 && height <= 250) || !(weight >= 20 && weight <= 300)
                || !(waist >= 40 && waist <= 200)) {
            showAlert(Alert.AlertType.WARNING, "數值不合理", "輸入的數值超出範圍",
                    "身高：100 ～ 250 公分\n體重：20 ～ 300 公斤\n腰圍：40 ～ 200 公分");
            return;
        }

        BMIPro bmi = new BMIPro(height, weight, waist,
                maleRadio.isSelected(), vegRadio.isSelected());

        bmiLabel.setText(String.format("%.1f", bmi.getBmi()));
        levelLabel.setText(bmi.suggest());
        reportArea.setText(bmi.getReport());

        // 依照等級換標籤的顏色
        levelLabel.getStyleClass().removeAll("level-thin", "level-normal", "level-over", "level-obese");
        levelLabel.getStyleClass().add(getLevelStyle(bmi.suggest()));

        if (popupCheck.isSelected()) {
            showAlert(Alert.AlertType.INFORMATION, "評估完成",
                    String.format("您的 BMI 是 %.1f，%s", bmi.getBmi(), bmi.suggest()),
                    bmi.getReport());
        }
    }

    // 體重等級對應的 CSS class 名稱
    private String getLevelStyle(String level) {
        switch (level) {
            case "體重過輕":
                return "level-thin";
            case "健康體重":
                return "level-normal";
            case "體重過重":
                return "level-over";
            default:
                return "level-obese";
        }
    }

    // 顯示提示視窗: type 決定圖示 (資訊、警告、錯誤)
    private void showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        setupAlert(alert, title, header, content);
        alert.showAndWait(); // 等使用者關閉視窗才繼續
    }

    // 顯示確認視窗，使用者按「確定」時傳回 true
    private boolean confirm(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        setupAlert(alert, title, header, content);
        Optional<ButtonType> answer = alert.showAndWait();
        return answer.isPresent() && answer.get() == ButtonType.OK;
    }

    // 所有提示視窗共同的設定
    private void setupAlert(Alert alert, String title, String header, String content) {
        alert.initOwner(stage); // 提示視窗屬於主視窗，會顯示在主視窗上面
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        DialogPane pane = alert.getDialogPane();
        pane.getStylesheets().add(getClass().getResource("/css/style4.css").toExternalForm());
        pane.setMinHeight(Region.USE_PREF_SIZE); // 內容較長時，視窗自動加高
    }

    // 功能表「說明 > 判斷標準」：用資訊視窗顯示 BMI 和腰圍標準
    private void showStandard() {
        showAlert(Alert.AlertType.INFORMATION, "判斷標準", "成人健康體位標準",
                "BMI（男女相同）\n"
                + "　體重過輕：小於 18.5\n"
                + "　健康體重：18.5 以上，小於 24\n"
                + "　體重過重：24 以上，小於 27\n"
                + "　肥胖：27 以上\n\n"
                + "腰圍過大（男女不同）\n"
                + "　男性：90 公分以上\n"
                + "　女性：80 公分以上\n\n"
                + "資料來源：衛生福利部國民健康署");
    }

    // 清除資料：先跳出確認視窗，按「確定」才清除
    private void clearAll() {
        if (confirm("清除資料", "確定要清除所有資料嗎？", "清除之後無法復原。")) {
            heightField.clear();
            weightField.clear();
            waistField.clear();
            maleRadio.setSelected(true);
            meatRadio.setSelected(true);
            bmiLabel.setText("--");
            levelLabel.setText("尚未計算");
            levelLabel.getStyleClass().removeAll("level-thin", "level-normal", "level-over", "level-obese");
            reportArea.clear();
            heightField.requestFocus(); // 游標回到身高輸入框
        }
    }

    // 離開程式：先跳出確認視窗，按「確定」才關閉
    private void exitApp() {
        if (confirm("離開程式", "確定要離開嗎？", "按「確定」關閉程式。")) {
            stage.close();
        }
    }

    // 程式的進入點
    public static void main(String[] args) {
        launch(args);
    }
}

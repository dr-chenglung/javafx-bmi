# JavaFX BMI 計算器範例

這是 JavaFX 視窗程式的教學範例：從最簡單的 BMI 計算視窗開始，一步一步加上類別、CSS 美化、圖片，最後做成一個有功能表與對話框的「健康體重評估系統」。

每個版本都是一支可以單獨執行的程式，建議照版本順序閱讀與執行。

## 執行環境

- **JDK 11 以上**：JDK（Java Development Kit）是編譯和執行 Java 程式需要的工具。
- **Maven 專案**：Maven 是管理專案與套件的工具，`pom.xml` 已經寫好 JavaFX 21 的設定，第一次開啟專案時會自動下載 JavaFX，不需要自己安裝。
- **IDE**：建議用 NetBeans，也可以用 IntelliJ IDEA 或 VS Code。

## 程式一覽

程式都放在 `src/main/java/mis/javafxbmi/`，套件名稱是 `mis.javafxbmi`。

| 檔案 | 說明 |
|------|------|
| `AppStage.java` | 用「舞台劇」的順序理解 JavaFX 畫面：元件（演員）→ 容器（站位）→ Scene（布景）→ Stage（舞台）。 |
| `AppBMI.java` | **版本一**：最簡單的 BMI 視窗。用 GridPane 排好輸入框和按鈕，在按鈕事件裡直接計算 BMI。 |
| `AppBMI2.java` | **版本二**：計算交給 `BMI` 類別處理，輸入錯誤時用 `try-catch` 顯示提示。 |
| `AppBMI3.java` | **版本三**：加上標題、BMI 圖片和 `style.css`，讓畫面更好看。 |
| `AppLayout.java` | 版本四的版面骨架：只組合 BorderPane、VBox、HBox、GridPane 四種容器，先不寫事件。 |
| `AppBMI4.java` | **版本四**：健康體重評估系統，有功能表、性別與飲食選項、腰圍、評估報告與各種對話框。 |
| `BMI.java` | 版本二、三使用的 BMI 類別：計算 BMI 並判斷體重等級。 |
| `BMIPro.java` | 版本四使用的加強版 BMI 類別：加上性別、腰圍、健康體重範圍與飲食建議。 |

## 資源檔

資源檔放在 `src/main/resources/`，程式用 `getClass().getResource("/路徑")` 讀取，路徑從 `resources` 資料夾開始算。

| 檔案 | 使用的程式 |
|------|------------|
| `css/style.css` | 版本三的樣式 |
| `css/style4.css` | 版本四的樣式 |
| `images/bmi.png` | 版本三顯示的 BMI 分級圖 |

## 怎麼執行

### 方法一：在 NetBeans 執行單一程式（最簡單）

1. 用 NetBeans 開啟這個資料夾（File → Open Project）。
2. 在左邊的專案樹找到想執行的程式，例如 `AppBMI3.java`。
3. 在檔案上按右鍵，選 **Run File**。

### 方法二：用 Maven 執行

`pom.xml` 裡的 `mainClass` 決定 `mvn javafx:run` 要執行哪一支程式，目前設定的是版本一：

```xml
<mainClass>mis.javafxbmi.AppBMI</mainClass>
```

要執行其他版本時，把 `AppBMI` 改成 `AppBMI2`、`AppBMI3` 或 `AppBMI4`，再執行：

```bash
mvn clean javafx:run
```

在 NetBeans 按上方的綠色執行鈕（Run Project），效果也一樣。

## 專案結構

```
javafx-bmi/
├── pom.xml                      Maven 設定（JavaFX 套件、mainClass）
├── nbactions.xml                NetBeans 的執行設定
└── src/main/
    ├── java/
    │   ├── module-info.java     模組設定：宣告需要 javafx.controls
    │   └── mis/javafxbmi/       所有程式
    └── resources/
        ├── css/                 樣式檔
        └── images/              圖片
```

## 補充：BMI 的分級標準

`BMI.java` 與 `BMIPro.java` 採用台灣衛福部國健署的成人標準：BMI 小於 18.5 為體重過輕，18.5 到未滿 24 為正常範圍，24 以上為過重，27 以上為肥胖。`bmi.png` 圖上標示的是世界衛生組織（WHO）的國際標準（25 以上過重、30 以上肥胖），兩者的切點不同。

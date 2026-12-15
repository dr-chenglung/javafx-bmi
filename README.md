# JavaFX BMI 計算器範例

這是 JavaFX 視窗程式的教學範例：從最簡單的 BMI 計算視窗開始，一步一步加上類別、CSS 美化、圖片，最後做成一個有功能表與對話框的「健康體重評估系統」。

每個版本都是一支獨立的程式，建議照版本順序閱讀與執行（執行方式見下方「怎麼執行」）。

## 執行畫面

**版本四：健康體重評估系統**：輸入性別、身高、體重、腰圍和飲食習慣，算出 BMI、健康體重範圍與飲食建議。

<img src="docs/screenshots/v4.png" alt="版本四：健康體重評估系統" width="720">

| 版本一：最簡單的 BMI 視窗 | 版本三：加上 CSS 與 BMI 圖片 |
|:---:|:---:|
| <img src="docs/screenshots/v1.png" alt="版本一" width="350"> | <img src="docs/screenshots/v3.png" alt="版本三" width="300"> |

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

用 NetBeans 和用 VS Code 的執行方式不一樣，請看自己用的工具。

### 用 NetBeans：改 mainClass，再執行整個專案

NetBeans 一次只能執行一支程式，執行哪一支由 `pom.xml` 裡的 `mainClass` 決定。目前設定的是版本一：

```xml
<mainClass>mis.javafxbmi.AppBMI</mainClass>
```

1. 用 NetBeans 開啟這個資料夾（File → Open Project）。
2. 打開 `pom.xml`，把 `mainClass` 改成要執行的程式，格式是「套件名稱.類別名稱」。例如要執行版本三，就改成 `mis.javafxbmi.AppBMI3`。
3. 存檔後，按上方工具列的綠色執行鈕（Run Project）。

注意：不要對程式檔按右鍵選 Run File。JavaFX 程式要透過 `pom.xml` 裡的 javafx-maven-plugin 執行，Run File 不會經過它，會出現找不到 JavaFX 的錯誤。

### 用 VS Code：直接執行單一程式

VS Code 不用改 `mainClass`，想執行哪一支程式就直接執行它。

1. 先安裝擴充套件 **Extension Pack for Java**（微軟出的 Java 擴充套件組合）。
2. 用 VS Code 開啟這個資料夾（File → Open Folder），等右下角的 Java 專案載入完成。第一次開啟會下載 JavaFX，需要一點時間。
3. 打開想執行的程式，例如 `AppBMI3.java`，按 `main` 方法上方出現的 **Run**。

### 用 Maven 指令

不用 IDE 的話，也可以在專案資料夾用 Maven 指令執行。這個方法跟 NetBeans 一樣，執行的是 `mainClass` 指定的程式：

```bash
mvn clean javafx:run
```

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

## 授權

本專案以 MIT 授權釋出，詳見 [LICENSE](LICENSE)。

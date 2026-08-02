# 持久型角色扮演引擎

這是一套以 Java 17 撰寫的輕量領域引擎，供持久型角色扮演插件與遊戲使用。它提供內容識別碼、內容註冊表、加權角色路線、順序式進度及冷卻時間等可重複使用的規則，不綁定任何特定世界觀、故事、地圖或內容包。

## 提供的介面

- `ContentDefinition` 與 `ContentRegistry`：建立穩定且經過驗證的內容識別碼
- `WeightedPath`：表達不可變的單一路線或混合路線
- `ProgressionStep` 與 `LinearProgression`：管理有順序的任務或劇情階段
- `CooldownBook`：以可測試的方式管理能力與事件冷卻時間
- 中性範例：示範遊戲如何定義自己的角色路線與裝備

引擎沒有執行期相依套件，也不包含 Paper 插件進入點。實際遊戲插件負責畫面呈現、資料保存、世界生成與內容定義，並使用本模組處理共用領域規則。

## 建置

```bash
./build.sh
```

腳本會編譯引擎、執行測試，並產生 `build/persistent-rpg-engine.jar`。

## 整合方式

將產生的 JAR 加入 Java 17 專案的編譯類別路徑。內容定義仍保留在使用引擎的專案中：

```java
record Item(String id, int power) implements ContentDefinition {}

ContentRegistry<Item> items = new ContentRegistry<>();
items.register(new Item("training_blade", 4));

WeightedPath<String> path = WeightedPath.mixed("guard", "scout", 70);
```

內容進入執行期狀態前，引擎會先拒絕重複或格式錯誤的識別碼，以及無效的路線比例。

## 儲存庫邊界

本儲存庫刻意保持設定中立。不得提交私有內容包、來源材料、研究筆記、伺服器資料、世界檔案、玩家資料或建置產物。`tools/check-public-tree.sh` 會在提交前及持續整合流程中檢查這項邊界。

遊戲專用名稱、對話、地圖、任務、素材與平衡數值應放在獨立的內容儲存庫。公開範例必須獨立撰寫，並只使用中性的示範內容。

## 授權

引擎原始碼採用 [MIT 授權條款](LICENSE)，另提供[繁體中文參考譯本](LICENSE.zh-TW.md)。此授權只適用於本儲存庫內的檔案，不授予任何第三方世界觀或外部內容的使用權。

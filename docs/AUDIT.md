# 審核同架構

## 來源版本

| 模組 | Commit／版本 | 原本支援 |
|---|---|---|
| MacawsDoors | `24b5b4a`（2024-02-12），另以官方 26.3 jar 1.1.5 核對資源 | 1.20.4 Forge（source）、26.3（只有 jar） |
| Malisis-Doors-Revived | `9b3f608`（2026-09-26） | NeoForge |
| Malisis-Core-Revived | `27b8a49`（2026-09-26） | NeoForge |
| DramaticDoors | `74e5de8`（2026-05-20） | 多平台 |
| ExtraDoors | `173b6f4`（2021-01-01，`1.16` branch） | 1.16 Fabric |
| door-knocking | `2cfe5e5`（2025-05-25） | 多平台 |

## 結構

```
common/                 共用工具、註冊、設定（唔依賴任何 mod loader）
libraries/malisis_core/ 動畫、多格方塊、渲染
modules/macaws_doors/   mcwdoors
modules/malisis_doors/  malisisdoors
modules/dramatic_doors/ dramaticdoors
modules/extra_doors/    extradoors
modules/door_knocking/  door_knocking
integrations/           Macaw／Dramatic 門嘅原地動畫（只限 client）
platforms/neoforge/     NeoForge 專用 code 同 metadata（由根目錄 build）
platforms/forge/        Forge 專用 code，獨立 Gradle build
platforms/fabric/       Fabric 專用 code，獨立 Gradle build
platforms/vanilla/      Forge 同 Fabric 共用，補返 NeoForge 先有嘅功能
gradle/other-loaders.gradle  Forge 同 Fabric 嘅共用 build 步驟
licensing/              各項目授權
tests/                  遊戲內測試，唔會放入 jar
```

三個 loader 用同一份 code 同資源。每個平台各自提供同名嘅 `ultimatedoors.platform.*` class，處理註冊、事件、渲染等分別。NeoForge 嘅資源條件喺 build 時自動轉成 `forge:condition` 或 `fabric:load_conditions`。

NeoForge 同 Forge 嘅 `mods.toml` 有七個 `[[mods]]`：`ultimatedoors`、`malisiscore`、`malisisdoors`、`mcwdoors`、`dramaticdoors`、`extradoors`、`door_knocking`。Fabric 一個 jar 只可以有一個 mod，所以用 `ultimatedoors`，其餘六個寫喺 `provides`。多個模組改同一個 tag（例如 `minecraft:doors`）時，build 會合併；其他重複檔案會令 build 失敗。

### 各 loader 嘅特別處理

- **Fabric**：動態註冊嘅門要等其他 mod 註冊完，所以喺 Fabric API 凍結註冊表之前一刻先註冊。設定係 `config/malisisdoors.json`，入 server 時同步。
- **Forge**：registry alias 本身唔支援讀取 chunk 用嘅 holder，舊 ID 會消失，用 mixin 補返。Forge 嘅 Mixin 未認得 Java 25，設定檔寫 `JAVA_21`。
- **Forge 冇 JEI、REI、Jade、WTHIT**：製作時搵唔到 Forge 26.4.1 版本，所以唔包括相關 code。

## 發現嘅重疊同處理

| 重疊 | 處理 |
|---|---|
| Malisis Doors Revived 會為每道 Macaw 門註冊 `animated/mcwdoors/*` 複製品 | 移除，改為喺原方塊上播動畫；舊 ID 用 registry alias 指返原方塊 |
| Dramatic Doors 本身有 Macaw 高門 | 保留，係唯一嘅高門；註冊時去除重複 |
| Door Knocking 只睇原版 tag，而且原版 NeoForge 入口只喺 client 載入 | 改為 server 判斷及廣播聲音；加入 class、tag、多格方塊識別 |
| Dramatic Doors 一啲相容 code 依賴未有 26.4 版嘅 mod | 移除 Create、FramedBlocks、Quark、AutomaticDoors 部分 |

## 原地動畫點運作

1. Client 見到門嘅 `OPEN` 改變（`ClientLevel.sendBlockUpdated` mixin）。Chunk 載入唔會觸發。
2. 播放期間將嗰格嘅 model 由 chunk mesh 抽走，改為畫一個郁動嘅 model。
3. 動作由「關」同「開」兩個 model 嘅位置自動推算：轉咗方向就繞門鉸旋轉，否則平移。
4. 播完放返原本 model。

伺服器端冇改動：冇 block entity、冇額外封包、冇額外存檔。捲閘由箱底滑出，超出部分會裁走。

## 順手修正嘅問題

- 26.4 會靜靜忽略舊格式 loot table 條件，令 Malisis 嘅兩格門跌兩件：106 個 loot table 已轉換。
- 銅製高門用斧頭刮蠟／刮鏽時會被相鄰方塊改返：改用唔更新鄰居嘅轉換。
- Dramatic Doors：部分矮門用咗高門 class；紅石狀態冇變都會播聲；`toggleDoor` 會將底格寫成中格。
- NeoForge 同 Forge 會同時建立幾個 mod，佢哋一齊寫入共用嘅登記表，間中會令遊戲開唔到（`ConcurrentModificationException`）：登記表已上鎖。模擬 5,000 次：之前 14 次出錯、7 次漏登記，之後 0 次。
- 加入原版新木材 poplar 嘅動畫門、高門、矮門。
- Fabric 1.21.11 或之前嘅 jar 入面，原版 method 嘅名同 source 唔同，所以用名去判斷其他 mod 嘅門有冇自己嘅行為永遠判斷錯：改為睇參數類型。
- Fabric 1.21.1 或之前，原版會將 Hi-tech 門同 Forcefield 畫兩次（MC-112730，Forge 同 NeoForge 自己修咗），玻璃近乎唔透明：改為只畫一次。

## 測試

同一套遊戲內測試喺 NeoForge、Forge、Fabric 都跑過，每個 loader 35 項全部通過：

| 測試 | 範圍 |
|---|---|
| 放置、空間不足、開關、拆除（生存／創造、每一格、地板消失）、爆炸、紅石、浸水 | 全部 555 道 Macaw + Dramatic 門 |
| Chunk 存檔、卸載、重新載入 | 639 道門 |
| 敲門 | 721 種門、活板門、柵欄門 |
| 敲門條件、銅門打蠟／刮鏽、捲閘、舊複製品轉換、村民行過高門 | 各自測試 |
| Malisis 開、關、拆除 | 19 種代表 |

Client 測試檢查 93,690 個 block state 同 625 件物品嘅 model、貼圖、英文名，並逐 tick 截圖。三個 loader 都係 0 個問題。需要一個平地世界，放喺 `runs/clienttest/saves/test`（Forge、Fabric 係各自資料夾內嘅 `runs/`）：

- NeoForge：`./gradlew runClientTest`
- Forge：`./gradlew runClient -PwithTests`
- Fabric：`./gradlew runClientTest`

正式 jar 亦放入過真正嘅 server：NeoForge 26.4.0.34-beta、NeoForge 26.4.1.5-beta、Forge 26.4.1-68.0.1、Fabric 26.4.1（Loader 0.20.1）。開機、放門、重開，門全部保留。Client 測試用開發環境跑，唔係用正式 launcher。

### 舊版本

`versions/` 由 26.4 嘅 code 推出舊版本，每個版本 × 每個 loader 都重新跑過以上測試：

| Minecraft | 遊戲內測試 | Client 測試 | 正式 server（開機、放門、重開） |
|---|---|---|---|
| 26.3 | 三個 loader 35/35 | 93,690 個 state、625 件物品、0 個問題 | 三個 loader 通過 |
| 26.2 | 三個 loader 34/34 | 90,362 個 state、601 件物品、0 個問題 | 三個 loader 通過 |
| 26.1.2 | 三個 loader 34/34 | 90,362 個 state、601 件物品、0 個問題 | 三個 loader 通過 |
| 1.21.11 | 三個 loader 34/34 | 90,362 個 state、601 件物品、0 個問題 | 三個 loader 通過 |
| 1.21.1 | 三個 loader 33/33 | 87,026 個 state、576 件物品、0 個問題 | 三個 loader 通過 |
| 1.20.1 | 三個 loader 32/32 | 83,442 個 state、560 件物品、0 個問題 | 三個 loader 通過，另外 Forge 47.1.0 同 Fabric API 0.92.0 |
| 26.1、26.1.1 | 冇跑 | 冇跑 | 用同一個 26.1 jar，三個 loader 通過 |

26.2 或之前少一項，係原版 poplar 門（嗰陣未有）。1.21.1 嘅遊戲冇新版嘅 test 資料，所以測試改用嗰陣嘅 GameTest API 登記。

1.20.1 冇銅門，所以銅門測試換成物品資料測試：合成馬車門，放低再拆，框架材料同設定要保留；同時檢查冇配方因為材料唔存在而整唔到。

1.21.11 或之前要自己指定方塊嘅 render layer（之後嘅版本由貼圖自動判斷），client 測試會檢查冇方塊用咗唔透明嗰層。

**未測試**：多人連線下真人遊玩、真實舊世界升級、任何第三方 mod（包括 shader／Sodium 類渲染 mod）、音效實際播放。

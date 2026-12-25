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
- **Forge 冇 JEI、REI、Jade、WTHIT**：製作時搵唔到 Forge 26.4.1 版本，所以 1.20.2 或以上嘅 Forge 都唔包括相關 code。

## 發現嘅重疊同處理

| 重疊 | 處理 |
|---|---|
| Malisis Doors Revived 會為每道 Macaw 門註冊 `animated/mcwdoors/*` 複製品 | 移除，改為喺原方塊上播動畫；舊 ID 用 registry alias 指返原方塊 |
| Dramatic Doors 本身有 Macaw 高門 | 保留，係唯一嘅高門；註冊時去除重複 |
| Door Knocking 只睇原版 tag，而且原版 NeoForge 入口只喺 client 載入 | 改為 server 判斷及廣播聲音；加入 class、tag、多格方塊識別 |
| Extra Doors 靠 Couplings、Lithium 同 ProgrammerArt 嘅相容 code | 移除（冇新版或者用唔到）；門嘅行為唔受影響 |
| Extra Doors 同後來嘅原版都有竹門、竹活板門 | 兩種都保留：`extradoors:bamboo_door` 用竹整、唔理紅石；`minecraft:bamboo_door` 用竹板整 |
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

- 26.2、26.1.x 同 1.21.11：配方解鎖嘅 advancement 用咗 26.3 嘅格式，所以攞到材料都唔會解鎖配方。
- 1.21.1 同 1.20.1：光照 thread 讀取門嘅資料時可能同主 thread 互相等候而卡死，改為唔等候。
- 1.21.10 嘅 Forge：pack metadata 嘅格式範圍要同時符合 client 同 server。
- **1.1.1：26.4 門工廠嘅按鈕撳唔到。** 26.4 將物品格變成 widget，同一個 `Slot.Section` 嘅格會合成一個長方形；成品格同材料格用咗同一組，個長方形就遮住 13 粒按鈕入面第一行以外嘅按鈕。成品格而家用 `RESULT`。順手分開咗遮住「Frame」「Bottom」嘅按鈕。Client test 會檢查有冇嘢遮住按鈕（舊 code：13 粒都有遮到，新 code：0）。

## 測試

同一套遊戲內測試喺 NeoForge、Forge、Fabric 都跑過，26.4 每個 loader 44 項全部通過：

| 測試 | 範圍 |
|---|---|
| 放置、空間不足、開關、拆除（生存／創造、每一格、地板消失）、爆炸、紅石、浸水 | 全部 Macaw、Dramatic 同 Extra Doors 門 |
| Chunk 存檔、卸載、重新載入 | 全部模組嘅門 |
| 敲門 | 全部門、活板門、柵欄門 |
| 敲門條件、銅門打蠟／刮鏽、捲閘、舊複製品轉換、村民行過高門 | 各自測試 |
| Malisis 開、關、拆除 | 19 種代表 |
| Extra Doors：金（紅石鎖）、竹（唔理紅石）、玻璃（脈衝）、紫珀（傳送、冇位、冇地板） | 每種門同活板門 |

Client 測試檢查 96,570 個 block state 同 655 件物品嘅 model、貼圖、英文名，並逐 tick 截圖。三個 loader 都係 0 個問題。需要一個平地世界，放喺 `runs/clienttest/saves/test`（Forge、Fabric 係各自資料夾內嘅 `runs/`）：

- NeoForge：`./gradlew runClientTest`
- Forge：`./gradlew runClient -PwithTests`
- Fabric：`./gradlew runClientTest`

正式 jar 亦放入過真正嘅 server：NeoForge 26.4.0.34-beta、NeoForge 26.4.1.5-beta、Forge 26.4.1-68.0.1、Fabric 26.4.1（Loader 0.20.1）。開機、放門、重開，門全部保留。Client 測試用開發環境跑，唔係用正式 launcher。

### 舊版本

`versions/` 由 26.4 嘅 code 推出舊版本，每個版本 × 每個 loader 都重新跑過以上測試，全部通過，client 測試全部 0 個問題（1.19.4 或之前冇 NeoForge）：

| Minecraft | 遊戲內測試（每個 loader） | Block state | 物品 | 用最終 jar 試過嘅正式 server（開機、放門、重開） |
|---|---|---|---|---|
| 26.4.x | 44 | 96,570 | 655 | 26.4（NeoForge）、26.4.1 |
| 26.3 | 44 | 96,570 | 655 | 26.3 |
| 26.2 | 43 | 93,242 | 631 | 26.2 |
| 26.1.x | 43 | 93,242 | 631 | 26.1、26.1.1（Fabric 冇試）、26.1.2 |
| 1.21.11 | 43 | 93,242 | 631 | 1.21.11 |
| 1.21.9–10 | 43 | 93,242 | 631 | 1.21.9、1.21.10 |
| 1.21.6–8 | 43 | 93,242 | 631 | 1.21.6、1.21.7、1.21.8 |
| 1.21.5 | 43 | 93,242 | 631 | 1.21.5 |
| 1.21.4 | 42 | 93,242 | 631 | 1.21.4 |
| 1.21.2–3 | 42 | 93,242 | 631 | 1.21.2（Forge 冇出過）、1.21.3 |
| 1.21–1.21.1 | 43 | 89,906 | 606 | 1.21、1.21.1 |
| 1.20.5–6 | 43 | 89,906 | 606 | 1.20.5（Forge 冇出過）、1.20.6 |
| 1.20.3–4 | 44 | 89,906 | 606 | 1.20.3（Forge 未支援）、1.20.4 |
| 1.20.2 | 42 | 86,322 | 590 | 1.20.2 |
| 1.20–1.20.1 | 42 | 86,322 | 590 | 1.20（NeoForge 冇出過）、1.20.1 |
| 1.19.4 | 42 | 86,322 | 590 | 1.19.4 |
| 1.19.3 | 42 | 79,338 | 546 | 1.19.3 |
| 1.19–1.19.2 | 42 | 72,354 | 502 | 1.19（Forge 未支援）、1.19.1、1.19.2 |
| 1.18.2 | 42 | 65,370 | 458 | 1.18.2 |

測試數目唔同，因為有啲版本冇 poplar 或者銅門，亦有啲測試只適用於某啲版本。Client 測試喺每個 jar 對應嘅最新細版本跑。NeoForge 1.20.1 同 Forge 1.20.1 共用 code，client 測試只喺 Forge 跑過。

1.21.1 或之前嘅遊戲冇新版嘅 test 資料，所以測試改用嗰陣嘅 GameTest API 登記。1.20.2 或之前冇銅門，銅門測試換成物品資料測試：合成馬車門，放低再拆，框架材料同設定要保留。

1.21.11 或之前要自己指定方塊嘅 render layer（之後嘅版本由貼圖自動判斷），client 測試會檢查冇方塊用咗唔透明嗰層。

**未測試**：多人連線下真人遊玩、真實舊世界升級、任何第三方 mod（包括 shader／Sodium 類渲染 mod）、音效實際播放。

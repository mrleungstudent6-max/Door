# 審核同架構

## 來源版本

| 模組 | Commit／版本 | 原本支援 |
|---|---|---|
| MacawsDoors | `24b5b4a`（2024-02-12），另以官方 26.3 jar 1.1.5 核對資源 | 1.20.4 Forge（source）、26.3（只有 jar） |
| Malisis-Doors-Revived | `9b3f608`（2026-09-26） | NeoForge |
| Malisis-Core-Revived | `27b8a49`（2026-09-26） | NeoForge |
| DramaticDoors | `74e5de8`（2026-05-20） | 多平台 |
| door-knocking | `2cfe5e5`（2025-05-25） | 多平台 |

## 結構

```
common/                 mods.toml、access transformer、ultimatedoors mod、共用工具
libraries/malisis_core/ 動畫、多格方塊、渲染
modules/macaws_doors/   mcwdoors
modules/malisis_doors/  malisisdoors
modules/dramatic_doors/ dramaticdoors
modules/door_knocking/  door_knocking
integrations/           Macaw／Dramatic 門嘅原地動畫（只限 client）
licensing/              各項目授權
tests/                  遊戲內測試，唔會放入 jar
```

所有模組編譯成同一個 source set、同一個 jar。`neoforge.mods.toml` 有六個 `[[mods]]`：`ultimatedoors`、`malisiscore`、`malisisdoors`、`mcwdoors`、`dramaticdoors`、`door_knocking`。多個模組改同一個 tag（例如 `minecraft:doors`）時，build 會合併；其他重複檔案會令 build 失敗。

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
- 加入原版新木材 poplar 嘅動畫門、高門、矮門。

## 測試

`./gradlew runGameTestServer`（35 項，全部通過）：

| 測試 | 範圍 |
|---|---|
| 放置、空間不足、開關、拆除（生存／創造、每一格、地板消失）、爆炸、紅石、浸水 | 全部 555 道 Macaw + Dramatic 門 |
| Chunk 存檔、卸載、重新載入 | 639 道門 |
| 敲門 | 721 種門、活板門、柵欄門 |
| 敲門條件、銅門打蠟／刮鏽、捲閘、舊複製品轉換、村民行過高門 | 各自測試 |
| Malisis 開、關、拆除 | 19 種代表 |

`./gradlew runClientTest`（需要 `runs/clienttest/saves/test` 有一個平地世界）：檢查 93,690 個 block state 同 625 件物品嘅 model、貼圖、英文名，並逐 tick 截圖。0 個問題。

正式 jar 亦放入過真正嘅 NeoForge server 26.4.0.34-beta 同 26.4.1.5-beta：開機、放門、重開，門全部保留。

**未測試**：多人連線下真人遊玩、真實舊世界升級、任何第三方 mod（包括 shader／Sodium 類渲染 mod）、音效實際播放。

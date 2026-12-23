# Ultimate Doors — 4-in-1 NeoForge Mod

**Decorative, Animated, Tall & Interactive Doors.** 一個 jar，四個門 mod，互相配合。

| | |
|---|---|
| Minecraft | 26.4.x（在 26.4 同 26.4.1 測試過） |
| NeoForge | 26.4.0.34-beta 或以上 |
| Java | 25 |
| 下載 | [`release/UltimateDoors-NeoForge-26.4-1.0.0.jar`](release/UltimateDoors-NeoForge-26.4-1.0.0.jar) |

將個 jar 放入 `mods/`，client 同 server 都要裝。**唔好同原版 Macaw's Doors、Malisis Doors Revived、Malisis Core Revived、Dramatic Doors、Door Knocking 一齊裝**：mod ID 相同，會衝突。

![Animated doors](docs/images/animated-doors.png)

## 有咩功能

- **Macaw's Doors**（300 種方塊）：所有木材、Shoji、Metal、Jail、Modern、穀倉門、車庫捲閘、吊閘。
- **Malisis Doors**：有動畫嘅原版門／活板門／柵欄門、滑門、車庫門、工廠門、實驗室門、監獄門、Saloon、Hi-tech、3×3 大門、Forcefield、Door Factory。
- **Dramatic Doors**：三格高門同一格矮門，包括 Macaw 門嘅高門版本。
- **Door Knocking**：生存模式空手左擊就會敲門。

### 三個整合

1. **Macaw 門有 Malisis 動畫。** 直接喺原本嘅方塊上播動畫，冇註冊第二個方塊，所以配方、創造模式、舊世界、紅石全部照舊。
2. **高門、矮門都有動畫。** 每格各自播同一個動作，三格之間冇額外連繫，中途拆門都唔會壞。
3. **所有門都敲得到。** 唔止原版 `DoorBlock`：高門、矮門、車庫門、多格大門嘅任何一格、活板門、柵欄門都得；其他 mod 有 `open` 屬性、ID 有 `door` 嘅方塊亦會自動識別。

## 設定

- `malisisdoors` 設定（遊戲內 Mods → Malisis Doors Revived → Config）：`integrations.mcwdoors`、`integrations.dramaticdoors` 開關兩個 mod 嘅動畫。
- `config/door_knocking/main.json`：敲門音量、音高、音效（格式同原版一樣）。
- Dramatic Doors 嘅設定檔照舊。
- Data pack：`#ultimatedoors:knockable` 加入可敲方塊，`#ultimatedoors:not_knockable` 排除。

## 舊世界

所有 mod ID、方塊／物品 ID、namespace 保持不變。Malisis Doors Revived 以前為 Macaw 門產生嘅 `malisisdoors:animated/mcwdoors/*` 方塊會自動變返原本嘅 Macaw 門。升級前請先備份世界。

## 已知限制

- **Macaw's Doors 26.3 嘅 source code 冇公開。** 公開 repo 只到 1.20.4 Forge。呢度嘅 Java code 係由公開嘅 1.20.4 source 重新移植到 26.4，並用官方 MIT 授權嘅 26.3 jar（1.1.5）嘅資源檔同註冊表核對；**並非使用 26.3 source**。
- Dramatic Doors 嘅 Create、FramedBlocks、Quark、AutomaticDoors 專用功能已移除（需要嗰啲 mod 嘅 26.4 API）。
- Macaw 嘅 pale oak、poplar 門冇高門版本（原作者未有素材）。
- 其他 mod 嘅相容（JEI、REI、Jade、WTHIT，以及各木材 mod）只係編譯過或保留資料，**未喺遊戲內測試**。
- 啟動時 log 會有約 90 個 `Missing textures in model dramaticdoors:item/...` 警告，嚟自 Dramatic Doors 原本嘅檔案，對應未安裝嘅 mod，唔影響遊戲。

## 自己 build

需要 JDK 25，並將 `JAVA_HOME` 指向佢。

```bash
./gradlew build
```

成品喺 `build/libs/`。跑自動測試：

```bash
./gradlew runGameTestServer
```

項目結構同技術細節見 [docs/AUDIT.md](docs/AUDIT.md)。

## 原作者同授權

全部 MIT。授權全文喺 [`licensing/`](licensing) 同 jar 內 `META-INF/licenses/`。

| 模組 | 作者 | 來源 |
|---|---|---|
| Macaw's Doors | Sketch Macaw、Sketch Peachy | [sketchmacaw/MacawsDoors](https://github.com/sketchmacaw/MacawsDoors) |
| Malisis Doors Revived | Ordinastie（原作）、NadienDev / Modern Mods | [NadienDevMC/Malisis-Doors-Revived](https://github.com/NadienDevMC/Malisis-Doors-Revived)、[Ordinastie/MalisisDoors](https://github.com/Ordinastie/MalisisDoors) |
| Malisis Core Revived | PaleoCrafter、Ordinastie（原作）、Modern Mods | [Modern-Mods/Malisis-Core-Revived](https://github.com/Modern-Mods/Malisis-Core-Revived) |
| Dramatic Doors | FizzWare、Kitteh6660、WenXin2 | [Kitteh6660/DramaticDoors](https://github.com/Kitteh6660/DramaticDoors)、[TheFizzWare/DramaticDoors](https://github.com/TheFizzWare/DramaticDoors) |
| Door Knocking | Blodhgarm、froyo4u、FEEDEMFISH、crimulus | [Dragon-Seeker/door-knocking](https://github.com/Dragon-Seeker/door-knocking)、[MeowMC/Door-Knocker](https://github.com/MeowMC/Door-Knocker) |

呢個係非官方合集，同原作者冇關係。有問題請喺呢個 repo 回報，唔好搵原作者。

# CurseForge 介紹文同上載資料

下面第一部分可以直接貼上 CurseForge 介紹頁；第二部分係上載檔案時要填嘅資料。

## 一、介紹頁

### Ultimate Doors

**五個門模組合成一個：裝飾門、動畫門、高門矮門、功能門，還可以敲門。**
**Five door mods in one: decorative, animated, tall and special doors, and you can knock on them.**

（在這裡放影片 / video here）

![Animated doors](https://raw.githubusercontent.com/mrleungstudent6-max/Door/main/docs/images/animated-doors.png)

![Extra Doors](https://raw.githubusercontent.com/mrleungstudent6-max/Door/main/docs/images/extra-doors.png)

### 功能 / Features

- **裝飾門**：日式、穀倉、玻璃、現代、金屬、監獄門、車庫捲閘和吊閘。 *Japanese, barn, glass, modern, metal and jail doors, garage shutters and portcullises.*
- **動畫**：原版門、活板門、柵欄門、裝飾門、高門和矮門開關時都有動畫。 *Vanilla and added doors, trapdoors and fence gates open and close with an animation.*
- **大門**：馬車門、中世紀門、3×3 大門、車庫門、高科技門。 *Carriage, medieval, 3×3, garage and hi-tech doors.*
- **高門和矮門**：三格高或一格高。 *Doors that are three blocks or one block high.*
- **金門 Gold Door**：用手開關；有紅石信號時會鎖住。 *Opens by hand. A redstone signal locks it.*
- **玻璃門 Glass Door**：每次紅石脈衝轉換一次開關。 *Every redstone pulse toggles it.*
- **紫珀門 Purpur Door**：把你傳送到門的另一邊；對面沒有位置時才會打開。 *Teleports you to the other side. It opens only when there is no room there.*
- **竹門 Bamboo Door**：用手開關，不受紅石影響。 *Opens by hand and ignores redstone.*
- **敲門 Knocking**：生存模式空手左擊任何門。 *Left-click any door with an empty hand in survival mode.*
- **門工廠 Door Factory**：用一種門框和兩種方塊做自己的門，可以選開門方式、聲音和速度。 *Make your own door from a frame and two blocks, and choose its movement, sound and speed.*

### 使用方法 / How to use

1. 合成一扇門，放在地上，右擊開關。 *Craft a door, place it and right-click it.*
2. 想敲門：清空手上的物品，左擊門。 *To knock, empty your hand and left-click the door.*
3. 門工廠：放入 Frame（門框）、Top（上半）、Bottom（下半）三個方塊，按「Create door」，取出成品。 *Door Factory: put blocks in Frame, Top and Bottom, press "Create door" and take the door.*

### 配方 / Recipes

![Recipes](https://raw.githubusercontent.com/mrleungstudent6-max/Door/main/docs/images/recipes.png)

- 其他木材用相同圖樣。 *Other woods use the same patterns.*
- 矮門：在切石機放入一扇門，得到 2 扇。 *Short doors: one door in a stonecutter gives 2.*
- 其他裝飾門要先合成圖樣（print）；全部配方可以在遊戲的配方書查看。 *Other decorative doors need a print first. All recipes are in the recipe book.*

舊版本沒有的材料會改用以下材料 / Substitutes in older versions:

| Minecraft | 沒有的門 Missing doors | 圖樣的代替材料 Substitute for the print |
|---|---|---|
| 26.2 或之前 | Poplar | Chevron：銅門 copper door |
| 1.21.1 或之前 | Pale oak | Whispering：線 string |
| 1.20.6 或之前 | 銅門（1.20.3–1.20.6 是實驗內容） Copper (experimental in 1.20.3–1.20.6) | Chevron：銅錠 copper ingot |
| 1.19.4 或之前 | Cherry（1.19.4 是實驗內容） Cherry (experimental in 1.19.4) | Waffle：蜜脾 honeycomb；Bamboo：竹 bamboo |
| 1.19.2 或之前 | 竹木門 Bamboo wood | — |
| 1.18.2 | Mangrove | Swamp：睡蓮 lily pad |

### 成本 / Costs

這個模組不消耗經驗值或耐久度，門只需要合成材料。 *No XP and no durability cost: a door only costs its materials.*

| 門 Door | 材料 Materials | 數量 Result |
|---|---|---|
| 金門 Gold | 6 金錠 gold ingots | 3 |
| 玻璃門 Glass | 6 玻璃片 glass panes | 3 |
| 紫珀門 Purpur | 6 紫珀塊 purpur blocks | 3 |
| 竹門 Bamboo | 6 竹 bamboo | 3 |
| 有窗的門 With window | 1 扇門 door + 1 玻璃片 glass pane | 1 |
| 高門 Tall | 3 扇門 doors | 2 |
| 矮門 Short | 1 扇門 door（切石機 stonecutter） | 2 |

### 設定和權限 / Settings and permissions

- 可以開關三類門的動畫；以伺服器的設定為準。 *Animations can be switched off per mod. The settings of the server apply.*
  - NeoForge：Mods → Malisis Doors Revived → Config
  - Forge：世界資料夾的 `serverconfig/` *in the world folder*
  - Fabric：`config/malisisdoors.json`，重開遊戲後生效 *restart the game*
- 敲門的音量、音高和聲音：`config/door_knocking/main.json` *Volume, pitch and sound of the knocking.*
- 沒有指令，也不需要管理員權限。 *There are no commands and no permissions to set up.*

### 支援版本 / Supported versions

Minecraft 1.18.2–26.4.1，Fabric、Forge、NeoForge；每個檔案支援的版本見檔案頁。 *See the files page for the versions of each file.*

- **Client 和 server 都要安裝。** *Install it on both the client and the server.*
- **Fabric 版需要 Fabric API。** *The Fabric files need Fabric API.*
- 不要和原版 Macaw's Doors、Malisis Doors Revived、Malisis Core Revived、Dramatic Doors、Extra Doors 或 Door Knocking 一起安裝，會衝突。 *Do not install it together with these original mods: the mod IDs are the same.*

### 已知限制 / Known limits

- 舊版 Minecraft 的門款式較少，見上表。 *Older versions have fewer doors, see the table above.*
- 1.1.0 的 26.4／26.4.1 版，門工廠大部分按鈕按不到；1.1.1 已修正。 *In 1.1.0 for 26.4 and 26.4.1 most buttons of the Door Factory did not work. Fixed in 1.1.1.*
- Forge 1.20.2 或以上沒有 JEI、REI、Jade、WTHIT 支援。 *No JEI, REI, Jade or WTHIT support on Forge 1.20.2 or later.*
- 與其他模組的兼容性未在遊戲內測試；升級前請先備份世界。 *Compatibility with other mods has not been tested in the game. Back up your world first.*

### 鳴謝 / Credits

移植自 Macaw's Doors、Malisis Doors Revived、Malisis Core Revived、Dramatic Doors、Extra Doors 和 Door Knocking，多謝原作者。授權見 [licensing](https://github.com/mrleungstudent6-max/Door/tree/main/licensing)。 *Ported from these mods, with thanks to their authors. See the licences.*

NOT AN OFFICIAL MINECRAFT PRODUCT. NOT APPROVED BY OR ASSOCIATED WITH MOJANG OR MICROSOFT.

## 二、上載檔案

CurseForge Project ID：**1896395**。`release/` 入面嘅 jar 已經用呢個 ID 命名，每個 jar 只可以選表中嘅版本。想將 jar 按 loader 放入 ZIP 並檢查：

```bash
python3 tools/curseforge.py zip
```

| 檔案 Jar | Game versions | Loader | Java | Required dependency |
|---|---|---|---|---|
| `NeoForge26.4-UltimateDoors-1.1.1_projectid-1896395.jar` | 26.4.1, 26.4 | NeoForge | 25 | — |
| `Forge26.4.1-UltimateDoors-1.1.1_projectid-1896395.jar` | 26.4.1 | Forge | 25 | — |
| `Fabric26.4.1-UltimateDoors-1.1.1_projectid-1896395.jar` | 26.4.1 | Fabric | 25 | Fabric API |
| `NeoForge26.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.3 | NeoForge | 25 | — |
| `Forge26.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.3 | Forge | 25 | — |
| `Fabric26.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.3 | Fabric | 25 | Fabric API |
| `NeoForge26.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.2 | NeoForge | 25 | — |
| `Forge26.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.2 | Forge | 25 | — |
| `Fabric26.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.2 | Fabric | 25 | Fabric API |
| `NeoForge26.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.1.2, 26.1.1, 26.1 | NeoForge | 25 | — |
| `Forge26.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.1.2, 26.1.1, 26.1 | Forge | 25 | — |
| `Fabric26.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 26.1.2, 26.1.1, 26.1 | Fabric | 25 | Fabric API |
| `NeoForge1.21.11-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.11 | NeoForge | 21 | — |
| `Forge1.21.11-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.11 | Forge | 21 | — |
| `Fabric1.21.11-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.11 | Fabric | 21 | Fabric API |
| `NeoForge1.21.10-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.10, 1.21.9 | NeoForge | 21 | — |
| `Forge1.21.10-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.10, 1.21.9 | Forge | 21 | — |
| `Fabric1.21.10-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.10, 1.21.9 | Fabric | 21 | Fabric API |
| `NeoForge1.21.8-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.8, 1.21.7, 1.21.6 | NeoForge | 21 | — |
| `Forge1.21.8-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.8, 1.21.7, 1.21.6 | Forge | 21 | — |
| `Fabric1.21.8-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.8, 1.21.7, 1.21.6 | Fabric | 21 | Fabric API |
| `NeoForge1.21.5-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.5 | NeoForge | 21 | — |
| `Forge1.21.5-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.5 | Forge | 21 | — |
| `Fabric1.21.5-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.5 | Fabric | 21 | Fabric API |
| `NeoForge1.21.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.4 | NeoForge | 21 | — |
| `Forge1.21.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.4 | Forge | 21 | — |
| `Fabric1.21.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.4 | Fabric | 21 | Fabric API |
| `NeoForge1.21.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.3, 1.21.2 | NeoForge | 21 | — |
| `Forge1.21.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.3 | Forge | 21 | — |
| `Fabric1.21.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.3, 1.21.2 | Fabric | 21 | Fabric API |
| `NeoForge1.21.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.1, 1.21 | NeoForge | 21 | — |
| `Forge1.21.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.1, 1.21 | Forge | 21 | — |
| `Fabric1.21.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.21.1, 1.21 | Fabric | 21 | Fabric API |
| `NeoForge1.20.6-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.6, 1.20.5 | NeoForge | 21 | — |
| `Forge1.20.6-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.6 | Forge | 21 | — |
| `Fabric1.20.6-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.6, 1.20.5 | Fabric | 21 | Fabric API |
| `NeoForge1.20.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.4, 1.20.3 | NeoForge | 17 | — |
| `Forge1.20.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.4 | Forge | 17 | — |
| `Fabric1.20.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.4, 1.20.3 | Fabric | 17 | Fabric API |
| `NeoForge1.20.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.2 | NeoForge | 17 | — |
| `Forge1.20.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.2 | Forge | 17 | — |
| `Fabric1.20.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.2 | Fabric | 17 | Fabric API |
| `NeoForge1.20.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.1 | NeoForge | 17 | — |
| `Forge1.20.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.1, 1.20 | Forge | 17 | — |
| `Fabric1.20.1-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.20.1, 1.20 | Fabric | 17 | Fabric API |
| `Forge1.19.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.19.4 | Forge | 17 | — |
| `Fabric1.19.4-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.19.4 | Fabric | 17 | Fabric API |
| `Forge1.19.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.19.3 | Forge | 17 | — |
| `Fabric1.19.3-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.19.3 | Fabric | 17 | Fabric API |
| `Forge1.19.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.19.2, 1.19.1 | Forge | 17 | — |
| `Fabric1.19.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.19.2, 1.19.1, 1.19 | Fabric | 17 | Fabric API |
| `Forge1.18.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.18.2 | Forge | 17 | — |
| `Fabric1.18.2-UltimateDoors-1.1.0_projectid-1896395.jar` | 1.18.2 | Fabric | 17 | Fabric API |

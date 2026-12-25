# 舊版 Minecraft

主 code 永遠係最新版本（26.4.x）。呢度每個資料夾只放嗰個版本**唔同**嘅地方，build 時用 `-Pmc=<版本>` 揀，例如 `./gradlew build -Pmc=26.3`。

- `version.properties`：各 loader 同 API 嘅版本。`overlays` 係由新到舊要套用嘅資料夾，所以 26.2 會先套用 26.3 嘅改動。
- `changes.txt`：對現有檔案嘅修改。
  - `in <檔案>` 之後用 `<<<<`、`====`、`>>>>` 包住舊文字同新文字。搵唔到舊文字時 build 會失敗。
  - `regex <路徑> ::: <pattern> ::: <新文字>` 改晒所有符合嘅檔案。
  - `delete <路徑>` 移除檔案。
  - `drop-ids <pattern>` 移除未存在嘅方塊：佢哋嘅 data 檔案同 tag 入面嘅項目。
  - `old-loot-tables` 將 loot table 轉做 26.3 之前嘅格式；`old-recipe-triggers` 將 advancement 嘅 `recipe_unlocked` 都轉埋。
  - `old-ingredients` 將配方材料轉做 1.21.2 之前嘅物件格式；`old-item-models` 將 `assets/*/items` 轉做 1.21.4 之前嘅 item model。
  - `use <版本>/<資料夾>/<路徑>` 攞另一個版本資料夾嘅檔案。
  - `old-folders` 將 data 資料夾名改返眾數（1.21 之前）。
  - `old-data` 將 data 轉做 1.20.5 之前嘅格式：資料夾名用眾數、配方成品、物品條件、`copy_nbt`。
- `common`、`vanilla`、`neoforge`、`forge`、`fabric`、`tests-*`：完整檔案，會取代原本嘅檔案。入面嘅 `changes.txt` 只影響嗰個 loader。

`regex` 搵唔到嘢唔會報錯。`old-data` 同 `old-folders` 之後，路徑係眾數（`tags/blocks`、`advancements`）。

## `version.properties` 嘅特別設定

| 設定 | 用途 |
|---|---|
| `neo_version=-` | 冇 NeoForge |
| `jei_version`、`neo_jei_version`、`fabric_jei_version` | `-` 即係唔用 JEI |
| `srg_names` | 正式 Forge 用 SRG 名（1.20.2–1.20.4） |
| `neo_mods_toml` | NeoForge metadata 嘅檔名（1.20.4 或之前係 `mods.toml`） |
| `mod_classes` | Forge 開發環境靠 `MOD_CLASSES` 搵個 mod |
| `forge_test_mixins` | Forge 開發環境要喺指令列指定測試用嘅 mixin |
| `test_data_packs` | 測試世界要開嘅實驗內容 |
| `mixinextras_version` | 要放入 Forge jar 嘅 MixinExtras |

`gradle/maven/` 只有 NeoForge 1.20.2 缺少嘅 Gradle metadata，見入面嘅 README。

## 1.20.1 或之前

- 1.18.2 至 1.20.1 嘅 Forge 都由 `platforms/legacyforge` build。NeoForge 1.20.1 仲係 Forge 嘅 code，所以兩個都用 `forge` 資料夾：`-Pmc=1.20.1 -Pfml=forge` 或者 `-Pfml=neoforge`。
- 正式遊戲用 SRG 名，由 `ultimatedoors.refmap.json` 對應。開發環境唔會用到，所以改 mixin 之後一定要用正式 server 試個 jar。
- 1.20.1 未有 data component，物品資料用 `ultimatedoors.platform.ItemData` 存入 NBT。
- `ObfuscatedMethods` 靠參數類型認 method，唔靠名，因為 1.21.11 或之前正式遊戲嘅名唔同。

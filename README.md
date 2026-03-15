# 🐉 Monster-Hunter-Hub

一個基於現代技術棧的魔物獵人數據與配裝中心。
採用 **Spec-Driven Development (SDD)** 模式開發，確保前後端規格嚴謹對接。

## 🛠 技術棧 (Tech Stack)

- **Backend:** Java 21 (LTS), Spring Boot 3.x, Spring Data JPA, PostgreSQL, Spring Security (JWT)
- **Frontend:** React 18 (Vite), Tailwind CSS, TanStack Query
- **Database Architecture:** Monorepo 結構，確保全棧上下文同步。

## 📊 資料來源 (Data Source)
本專案數據源自 [gatheringhallstudios/MHWorldData](https://github.com/gatheringhallstudios/MHWorldData)。
- **邏輯說明：** 採集 `_base.csv` (數值/ID) 與 `_base_translations.csv` (多語言文本) 進行合併處理。

---

## 🗺 開發路線圖 (Development Roadmap)

### 🚀 第一階段：核心百科 (MVP) - 當前目標
*重點：建立地基與核心查詢功能。*
- [ ] **資料庫設計:** 實作 `monsters`, `monster_hitzones` (肉質表)。
  - *對照來源:* `monster_base.csv`, `monster_base_translations.csv`, `monster_hitzone.csv`
- [ ] **後端 API:** 提供魔物列表與詳情查詢（公開接口）。
- [ ] **前端展示:** 實作魔物卡片列表、關鍵字篩選、肉質分佈詳情頁。
- [ ] **技術驗證:** 完成 Swagger API 文件自動生成。

### 🌉 第二階段：狩獵回報 (Bridge)
*重點：打通魔物與素材的關聯。*
- [ ] **資料庫擴充:** 導入 `items`, `monster_rewards` (掉落率表)。
  - *對照來源:* `item_base.csv`, `item_base_translations.csv`, `monster_reward.csv`
- [ ] **功能實作:** - 魔物詳情頁增加「素材掉落清單」。
  - 實作「素材反向查詢」：點擊素材可看到哪些魔物會掉落。
- [ ] **安全認證:** 實作 JWT 登入系統，區分管理員與一般使用者。

### 🛡 第三階段：配裝大師 (Expansion)
*重點：構建完整的裝備與技能模擬系統。*
- [ ] **資料庫擴充:** 導入 `armors`, `skills`, `armor_skills`。

---

## 🤖 AI 開發指南 (AI Development Guide)

本專案高度依賴 GitHub Copilot 進行開發，請遵循以下指令集：

1. **同步規格：** 修改 `.github/specs/master_architecture_spec.md` 後，請使用 `@workspace` 進行更新。
2. **實作指令範例：**
   > `@workspace 參考 specs 規格，在 mhhub-backend 中實作符合 monster_base.csv 結構的 Entity。`
3. **資料匯入：** 提示 AI 處理 `translations.csv` 時需以 `id` 進行 Left Join。

---

## 📂 專案結構 (Structure)

- `.github/specs/`: **唯一真理來源**。
- `mhhub-backend/`: Spring Boot 21 後端專案。
- `mhhub-frontend/`: React 前端專案。

---

## ⚙️ 快速啟動
### Backend
`cd mhhub-backend && ./mvnw spring-boot:run`
### Frontend
`cd mhhub-frontend && npm install && npm run dev`
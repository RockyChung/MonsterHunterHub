# Monster Hunter Hub - Master Specification

## 1. Technical Stack
- Backend: Java 21, Spring Boot 3.x, JPA, PostgreSQL, Spring Security (JWT)
- Frontend: React (Vite), Tailwind CSS

## 2. Project Structure
- Backend root: /mhhub-backend
- Frontend root: /mhhub-frontend

## 3. Database Detailed Schema (Refined for MHWorldData)

### Table: monsters
# 這是將 monster_base.csv 與 monster_base_translations.csv 合併後的結果
- id: Integer (PK, 沿用原始 ID)
- name_en: String
- name_zh: String
- ecology_en: String
- description_zh: Text
- size: String (LARGE/SMALL)

### Table: monster_hitzones
# 對應 monster_hitzone.csv
- id: Integer (PK)
- monster_id: FK(monsters.id)
- part_zh: String (如：頭部、腹部)
- cut, blunt, shot: Integer (物理吸收)
- fire, water, ice, thunder, dragon: Integer (屬性吸收)
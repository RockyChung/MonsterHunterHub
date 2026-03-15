package com.rocky.mhhub.backend.monster.component;

import com.opencsv.CSVReader;
import com.rocky.mhhub.backend.monster.entity.Monster;
import com.rocky.mhhub.backend.monster.repository.MonsterRepository;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MonsterDataLoader implements CommandLineRunner {

    @Autowired
    private MonsterRepository monsterRepository;

    @Override
    public void run(String... args) {
        if (monsterRepository.count() > 0) return; // 避免重複匯入

        log.info("開始從 CSV 匯入魔物資料...");

        // 1. 讀取 Base 資料並暫存於 Map
        Map<Integer, Monster> monsterMap = new HashMap<>();
        Map<String, Monster> monsterByNameEn = new HashMap<>();

        try {
            // 使用 classpath 讀取，避免不同工作目錄導致找不到檔案
            try (InputStream input = new ClassPathResource("data/monster_base.csv").getInputStream();
                 CSVReader reader = new CSVReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
                String[] header = reader.readNext();
                if (header == null) {
                    log.warn("monster_base.csv 為空，略過匯入");
                    return;
                }
                Map<String, Integer> baseColumns = buildColumnIndex(header);
                int idCol = requiredColumn(baseColumns, "id");
                int nameEnCol = requiredColumn(baseColumns, "name_en");
                int ecologyEnCol = requiredColumn(baseColumns, "ecology_en");
                int sizeCol = requiredColumn(baseColumns, "size");

                String[] line;
                while ((line = reader.readNext()) != null) {
                    String idRaw = cell(line, idCol);
                    if (idRaw.isEmpty()) {
                        continue;
                    }

                    try {
                        Monster m = new Monster();
                        m.setId(Integer.parseInt(idRaw));
                        m.setNameEn(cell(line, nameEnCol));
                        m.setEcologyEn(cell(line, ecologyEnCol));
                        m.setSize(cell(line, sizeCol));
                        monsterMap.put(m.getId(), m);
                        monsterByNameEn.put(m.getNameEn(), m);
                    } catch (NumberFormatException ex) {
                        log.warn("略過 base 資料列，id 不是整數: {}", idRaw);
                    }
                }
            }

            // 2. 讀取 Translation 資料並合併
            try (InputStream input = new ClassPathResource("data/monster_base_translations.csv").getInputStream();
                 CSVReader reader = new CSVReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
                String[] header = reader.readNext();
                if (header == null) {
                    log.warn("monster_base_translations.csv 為空，略過翻譯合併");
                } else {
                    Map<String, Integer> translationColumns = buildColumnIndex(header);
                    int nameEnCol = requiredColumn(translationColumns, "name_en");
                    int nameZhCol = requiredColumn(translationColumns, "name_zh");
                    int descriptionZhCol = requiredColumn(translationColumns, "description_zh");

                    String[] line;
                    while ((line = reader.readNext()) != null) {
                        String nameEn = cell(line, nameEnCol);
                        if (nameEn.isEmpty()) {
                            continue;
                        }

                        Monster m = monsterByNameEn.get(nameEn);
                        if (m != null) {
                            m.setNameZh(cell(line, nameZhCol));
                            m.setDescriptionZh(cell(line, descriptionZhCol));
                        }
                    }
                }
            }

            // 3. 儲存到資料庫
            monsterRepository.saveAll(monsterMap.values());
            log.info("成功匯入 {} 隻魔物！", monsterMap.size());
        } catch (Exception ex) {
            // 匯入失敗時僅記錄錯誤，不中斷服務啟動
            log.error("匯入魔物 CSV 失敗，略過初始化：{}", ex.getMessage(), ex);
        }
    }

    private static Map<String, Integer> buildColumnIndex(String[] header) {
        Map<String, Integer> index = new HashMap<>();
        if (header == null) {
            return index;
        }
        for (int i = 0; i < header.length; i++) {
            index.put(header[i].trim().toLowerCase(), i);
        }
        return index;
    }

    private static int requiredColumn(Map<String, Integer> columns, String columnName) {
        Integer idx = columns.get(columnName);
        if (idx == null) {
            throw new IllegalArgumentException("CSV 缺少必要欄位: " + columnName);
        }
        return idx;
    }

    private static String cell(String[] row, int index) {
        if (row == null || index < 0 || index >= row.length || row[index] == null) {
            return "";
        }
        return row[index].trim();
    }
}

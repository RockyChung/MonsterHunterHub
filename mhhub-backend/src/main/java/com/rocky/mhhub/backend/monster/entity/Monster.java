package com.rocky.mhhub.backend.monster.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "monsters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Monster {
    
    @Id
    private Integer id; // 沿用 MHWorldData 的 ID
    private String nameEn;
    private String nameZh;
    private String ecologyEn;
    @Column(columnDefinition = "TEXT")
    private String descriptionZh;
    private String size; // LARGE / SMALL

    @OneToMany(mappedBy = "monster", cascade = CascadeType.ALL)
    private List<MonsterHitzone> hitzones;
}

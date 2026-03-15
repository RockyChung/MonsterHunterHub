package com.rocky.mhhub.backend.monster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "monster_hitzones")
@Data
public class MonsterHitzone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "monster_id")
    private Monster monster;

    private String partZh;
    private Integer cut;
    private Integer blunt;
    private Integer shot;
    private Integer fire;
    private Integer water;
    private Integer ice;
    private Integer thunder;
    private Integer dragon;
}

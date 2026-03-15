package com.rocky.mhhub.backend.monster.repository;

import com.rocky.mhhub.backend.monster.entity.Monster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonsterRepository extends JpaRepository<Monster, Integer> {
}


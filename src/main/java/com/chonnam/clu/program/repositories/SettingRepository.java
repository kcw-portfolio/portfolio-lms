package com.chonnam.clu.program.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chonnam.clu.program.models.Setting;

public interface SettingRepository extends JpaRepository<Setting, Long> {

	Setting findBySeq(Long seq);	// retrieve
}

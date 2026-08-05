package com.chineselearningapp.repository;

import com.chineselearningapp.entity.HanziEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HanziRepository extends JpaRepository<HanziEntry, Long> {
    Optional<HanziEntry> findByHanzi(String hanzi);

    List<HanziEntry> findByPinyinIgnoreCase(String pinyin);

    List<HanziEntry> findByEnglishContainingIgnoreCase(String english);

    Optional<HanziEntry> findByHanziAndPinyin(String hanzi, String pinyin);
}

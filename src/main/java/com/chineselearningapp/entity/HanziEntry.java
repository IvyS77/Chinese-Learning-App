package com.chineselearningapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hanzi_dictionary", indexes = {
    @Index(name = "idx_hanzi", columnList = "hanzi"),
    @Index(name = "idx_pinyin", columnList = "pinyin"),
    @Index(name = "idx_english", columnList = "english")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HanziEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String hanzi;

    @Column(nullable = false, length = 100)
    private String pinyin;

    @Column(columnDefinition = "TEXT")
    private String english;

    @Column(nullable = false, length = 50)
    private String traditional;

    @Column(columnDefinition = "TEXT")
    private String definitions;
}

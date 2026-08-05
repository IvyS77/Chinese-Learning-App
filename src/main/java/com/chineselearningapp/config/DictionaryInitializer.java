package com.chineselearningapp.config;

import com.chineselearningapp.repository.HanziRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DictionaryInitializer implements CommandLineRunner {
    @Autowired
    private HanziRepository hanziRepository;

    @Autowired
    private CedictDataLoader cedictDataLoader;

    @Override
    public void run(String... args) throws Exception {
        if (hanziRepository.count() == 0) {
            System.out.println("Loading complete CC-CEDICT dictionary...");
            cedictDataLoader.loadCedictData();
        }
    }
}

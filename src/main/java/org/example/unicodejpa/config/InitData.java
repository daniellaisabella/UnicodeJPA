package org.example.unicodejpa.config;

import org.example.unicodejpa.model.Unicode;
import org.example.unicodejpa.repository.UnicodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class InitData implements CommandLineRunner {

    @Autowired
    private UnicodeRepository unicodeRepository;

    @Override
    public void run(String[] args ) throws Exception {
        Set<Character> setChar = new HashSet<>();


        for (char c = 0; c < 100; c++) {
            setChar.add(c);
        }

        for (Character c : setChar) {

            Unicode unicode = new Unicode();

            unicode.setBogstav(c);

            int i = c;
            unicode.setUnicode(i);

            unicodeRepository.save(unicode);
        }


    }
}

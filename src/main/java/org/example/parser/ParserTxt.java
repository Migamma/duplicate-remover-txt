package org.example.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ParserTxt {
    private final Path pathFile;

    public ParserTxt(String path) {
        this.pathFile = Path.of(path);
    }

    public List<String> parse(){
        List<String> result = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(pathFile, StandardCharsets.UTF_8)){
            String line;
            while ((line = reader.readLine()) != null){
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.strip().split("\\s+");
                for (int i = 0; i < parts.length; i ++){
                    result.add(parts[i]);
                }
            }
            return result;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

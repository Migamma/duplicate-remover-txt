package org.example.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ParserTxt {
    Path pathFile;
    ParserResult result;

    public ParserTxt(String path) {
        this.pathFile = Path.of(path);
    }

    public void parse(){
        try (BufferedReader reader = Files.newBufferedReader(pathFile, StandardCharsets.UTF_8)){
            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

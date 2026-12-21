package org.example.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ParserTxt {
    Path pathFile;
    ArrayList<String> result;

    public ParserTxt(String path) {
        this.pathFile = Path.of(path);
        result = new ArrayList<>();
    }

    public ArrayList<String> parse(){
        try (BufferedReader reader = Files.newBufferedReader(pathFile, StandardCharsets.UTF_8)){
            String line;
            while ((line = reader.readLine()) != null){
                String[] parts = line.split("\\s+");
                for (int i = 0; i < parts.length; i ++){
                    result.add(parts[i]);
                }
            }
            return result;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString(){
        String res = "Значения файла: ";
        for(int i = 0; i < result.size(); i ++){
            res += "\n" + result.get(i);
        }
        return res;
    }
}

package org.example.writer;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

public class NewFile {
    Path newPath;

    public NewFile(String path){
        newPath = Path.of(path);
    }

    public void writeNewFile(Set<String> line){
        try (BufferedWriter writer = Files.newBufferedWriter(newPath, StandardCharsets.UTF_8)){
            for (String word : line){
                writer.write(word);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

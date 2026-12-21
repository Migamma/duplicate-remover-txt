package org.example.writer;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

public class NewFile {
    private  final Path newPath;

    public NewFile(String path){
        newPath = Path.of(path);
    }

    public void writeNewFile(Set<String> line)  {
        createParentDirecrory(newPath);
        try (BufferedWriter writer = Files.newBufferedWriter(newPath, StandardCharsets.UTF_8)){
            for (String word : line){
                writer.write(word);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new WriterException("Не удалось создать файл" + e.getMessage());
        }
    }

    private static void createParentDirecrory(Path newPath) {
        Path parent = newPath.getParent();
        if (parent == null){
            return;
        }
        try {
            Files.createDirectories(parent);
        } catch (IOException e) {
            throw new WriterException("Не удалось создать родительскую директорию " + e.getMessage());
        }
    }
}

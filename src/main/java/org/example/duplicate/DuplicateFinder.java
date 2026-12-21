package org.example.duplicate;


import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DuplicateFinder {
    private final List<String> rawData;
    public DuplicateFinder(List<String> data) {
        this.rawData = data;
    }

    public Set<String> antiduplicate() {
        Set<String> result = new LinkedHashSet<>();
        for (int i = 0; i < rawData.size(); i++){
            result.add(rawData.get(i));
        }
        return result;
    }

    @Override
    public String toString() {
        String res = "Данные: ";
        for (int i = 0; i < rawData.size(); i++) {
            res += "\n" + rawData.get(i);
        }
        return res;
    }
}

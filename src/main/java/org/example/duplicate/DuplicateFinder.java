package org.example.duplicate;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DuplicateFinder {
    ArrayList<String> rawData;
    public DuplicateFinder(ArrayList<String> data) {
        this.rawData = data;
    }

    public Set<String> antiduplicate() {
        Set<String> result = new HashSet<>();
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

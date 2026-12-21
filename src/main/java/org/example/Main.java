package org.example;

import org.example.duplicate.DuplicateFinder;
import org.example.parser.ParserTxt;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        ParserTxt parser = new ParserTxt(args[0]);

        DuplicateFinder analyzer = new DuplicateFinder(parser.parse());

        System.out.println(analyzer.toString());

        System.out.println("======================================");

        Set<String> data = analyzer.antiduplicate();


        String res = "Значения файла: ";
        for(String value : data){
            res += "\n" + value;
        }
        System.out.println(res);
    }
}
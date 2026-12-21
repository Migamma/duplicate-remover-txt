package org.example;

import org.example.duplicate.DuplicateFinder;
import org.example.parser.ParserTxt;
import org.example.writer.NewFile;

import java.io.IOException;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        if (args.length == 2){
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

            NewFile out = new NewFile(args[1]);
            out.writeNewFile(data);
        } else{
            System.out.println("Используте: /run.sh <input.txt> <output.txt>");
            System.exit(1);
        }
    }

}
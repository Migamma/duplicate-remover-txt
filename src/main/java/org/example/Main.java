package org.example;

import org.example.parser.ParserTxt;

public class Main {
    public static void main(String[] args) {
        ParserTxt parser = new ParserTxt(args[0]);

        parser.parse();
    }
}
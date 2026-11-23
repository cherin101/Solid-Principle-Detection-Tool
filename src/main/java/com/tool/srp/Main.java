package com.tool.srp;
import com.tool.srp.Analyser.FileReader;

public class Main {
    public static void main(String[] args) {
        // System.out.println("Solid Principle Detection Tool");
        String filePath = FileReader.readFile();
        if (filePath != null) {
            System.out.println("\n" + filePath);
        }
    }
}

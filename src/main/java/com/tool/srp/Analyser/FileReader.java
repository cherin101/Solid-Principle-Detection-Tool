package com.tool.srp.Analyser;

import java.awt.FileDialog;
import java.awt.Frame;

public class FileReader {
    
    public static void main(String[] args) {
        readFile();
    }

    public static void readFile() {
        FileDialog fileDialog = new FileDialog((Frame) null, "Select a file to open", FileDialog.LOAD);
        fileDialog.setVisible(true);
        String filePath = fileDialog.getFile();
        // Process the selected file path
        if (filePath != null) {
            if (filePath.endsWith(".java")) {
                System.out.println("Selected Java file: " + filePath +"\nOK");
            } else {
                System.out.println("Selected file is not a Java file.");
            }
        } else {
            System.out.println("No file selected.");
        }
    }
}

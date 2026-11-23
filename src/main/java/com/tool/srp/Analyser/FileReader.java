package com.tool.srp.Analyser;

import java.awt.FileDialog;
import java.awt.Frame;

public class FileReader {

    public static String readFile() {
        FileDialog fileDialog = new FileDialog((Frame) null, "Select a file to open", FileDialog.LOAD);
        fileDialog.setVisible(true);
        String fileName = fileDialog.getFile();
        String filePath = fileDialog.getDirectory();
        // Process the selected file path
        if (filePath != null) {
            if (fileName.endsWith(".java")) {
                System.out.println("Selected file is a Java file.");
            } else {
                System.out.println("Selected file is not a Java file.");
                return null;
            }
        } else {
            System.out.println("No file selected.");
            return null;
        }
        return filePath + fileName;
    }
}

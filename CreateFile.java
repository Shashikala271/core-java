package com.xworkz.exceptionhandling.filehandling.createfile;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;

public class CreateFile {


    public static void main(String[] args) {
        System.out.println("main started");
        File file = new File("C:\\Users\\user\\OneDrive\\Documents\\dummy.txt");

        try{
            file.createNewFile();
            //BufferedWriter
            // api-apache poi= read from excel
            //api-jdbc=from db to java
            System.out.println(file);
        }catch (IOException e){
            System.out.println(e);
        }
    }
}

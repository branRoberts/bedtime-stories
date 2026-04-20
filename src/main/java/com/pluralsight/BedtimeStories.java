package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class BedtimeStories {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Want file do you want?");
            FileReader fileReader = new FileReader(scanner.nextLine());
            BufferedReader br = new BufferedReader(fileReader);
            String line;
            int lineCounter = 0;
            while ((line = br.readLine()) != null) {
                lineCounter++;
                System.out.println(lineCounter + ". " + line);
                fileReader.close();
                br.close();

            }
        }catch (Exception e){
            System.out.println("Error");
        }

    }
}

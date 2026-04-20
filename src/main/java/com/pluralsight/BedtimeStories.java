package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;

public class BedtimeStories {
    public static void main(String[] args) {
        try {

            FileReader fileReader = new FileReader("hansel_and_gretel.txt");
            BufferedReader br = new BufferedReader(fileReader);
            String line;
            int lineCounter = 0;
            while ((line = br.readLine()) != null) {
                lineCounter++;
                System.out.println(lineCounter + ". " + line);
            }
        }catch (Exception e){
            System.out.println("Error");
        }

    }
}

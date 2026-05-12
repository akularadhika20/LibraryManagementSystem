package utils;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVHandler {

    public static List<String[]> readCSV(String filePath) {

        List<String[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }

    public static void writeCSV(String filePath,
                                List<String> lines) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(filePath))) {

            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

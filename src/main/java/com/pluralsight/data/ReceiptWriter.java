package com.pluralsight.data;

import java.io.*;
import java.time.format.*;
import java.util.*;
import java.time.*;

public class ReceiptWriter {
    static ArrayList<String> receiptStrings = new ArrayList<>();
    static int receiptCountOffset = 0;

    public static void exportReceipt(boolean append) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm:ss");

        String nameReceipt = now.format(formatter)+".txt";
        if (append) nameReceipt += (receiptStrings.size() - 1) + receiptCountOffset;
        try {
            FileWriter fileWriter = new FileWriter(nameReceipt, append);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.append(receiptStrings.get(receiptStrings.size()-1));

            bufferedWriter.newLine();
            bufferedWriter.close();
        } catch(IOException e) {print(String.valueOf(e));}
    }

    public static void print(String text){
        System.out.println(text);
    }

    public static void addToReceipts(String receipt) {
        receiptStrings.add(receipt);
    }
}

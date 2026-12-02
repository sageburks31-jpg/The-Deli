package com.pluralsight.data;

import java.io.*;
import java.util.*;

public class ReceiptWriter {
    static ArrayList<String> receiptStrings = new ArrayList<>();
    static String receiptName = "Receipt";

    public static void exportReceipt(boolean append) {
        String nameReceipt = receiptName;
        if (append) nameReceipt += receiptStrings.size()-1;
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

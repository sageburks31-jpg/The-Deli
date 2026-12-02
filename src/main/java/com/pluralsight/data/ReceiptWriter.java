package com.pluralsight.data;

import java.io.*;
import java.util.*;

public class ReceiptWriter {
    static ArrayList<String> receiptStrings = new ArrayList<>();
    static String receiptName = "Receipt";

    public static void exportReceipt(boolean append) {
        try {
            FileWriter fileWriter = new FileWriter(receiptName, append);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.append(receiptStrings.get(receiptStrings.size()-1));

            bufferedWriter.newLine();
            bufferedWriter.close();
        } catch(IOException e) {System.out.println(e);}
    }
}

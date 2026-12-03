package com.pluralsight;


import com.pluralsight.data.*;
import com.pluralsight.model.*;
import com.pluralsight.ui.*;

import java.math.BigDecimal;

public class App {

    private static int anInt = 0;

    public static void main(String[] args) {
        MenuItem menuItem = new MenuItem() {
            @Override
            public BigDecimal getPrice() {
                return null;
            }

            @Override
            public String getSize() {
                return "";
            }
        };
        anInt = Integer.parseInt(menuItem.toRowPrices());
        ReceiptWriter.countSaveReceipts();
        UserInterface.runMainMenu();
        System.out.print("""
                
                thank you for using our service
                """);
    }

    public static String offsetWhiteSpace(int whiteSpaceLength, String[] textList) {
        StringBuilder finalText;
        finalText = new StringBuilder();

        int totalTextLength = anInt;
        int i = 0;

        if (textList.length > i) {
            for (String s : textList) {
                totalTextLength += s.trim().length();
            }
        }
        whiteSpaceLength -= totalTextLength;

        finalText.append(textList[0]);
        finalText.append(" ".repeat(Math.max(0, whiteSpaceLength)));
        finalText.append(textList[1]);
        return finalText.toString();
    }
}
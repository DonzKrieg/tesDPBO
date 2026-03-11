package com.mycompany.mod4;

import java.text.NumberFormat;
import java.util.Locale;

public class Mod4 {

    public static void main(String[] args) {
        Locale myIndonesianLocale = new Locale("in", "ID");
        NumberFormat formatter = NumberFormat.getCurrencyInstance(myIndonesianLocale);
        
        Publication book = new Publication();
        Publication book2 = new Publication();
        
        book.setTitle("Three Kingdom");
        book.setPrice(5000);
        book.setPage(67);
        
        book2.setTitle("a Pie");
        book2.setPrice(8400);
        book2.setPage(82);
        
        book.printHeader();
        book.printBookInfo();
        book2.printBookInfo();
        
        System.out.println("====================");
        System.out.println(book.getTitle() + "-" + "Pembelian Jilid: " + book.getPage());
        System.out.println(book2.getTitle() + "-" + "Pembelian Jilid: " + book2.getPage());
        System.out.println("====================");
        int bookPrice = book.getPrice() * book.getPage();
        int bookPrice2 = book2.getPrice() * book2.getPage();
        System.out.println(book.getTitle()+ " " + book.getPage() + " Jilid" + " (" + formatter.format(bookPrice) + ")");
        System.out.println(book2.getTitle()+ " " + book2.getPage() + " Jilid" + " (" + formatter.format(bookPrice2) + ")");
        System.out.println("====================");
        System.out.printf("Jumlah Total Pembelian: %s\n", formatter.format(bookPrice + bookPrice2));
    }
}

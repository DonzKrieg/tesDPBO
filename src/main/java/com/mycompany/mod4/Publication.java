package com.mycompany.mod4;

import java.text.NumberFormat;
import java.util.Locale;

public class Publication {
    private String title;
    private int price;
    private int page;
    
    Locale myIndonesianLocale = new Locale("in", "ID");
    NumberFormat formatter = NumberFormat.getCurrencyInstance(myIndonesianLocale);
    
    public void printHeader() {
        System.out.println("===== Mencari Informasi Buku =====");
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }
    
    public void printBookInfo() {
        System.out.println(title + "(Price List: " + formatter.format(getPrice()) + ")");
    }
}

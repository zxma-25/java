package com.mycompany.classexcersize;

public class Book{
    String title;
    String author;
    int price;

    public Book(String author,String title) {
        this.author = author;
        this.title = title;
    }

    public Book(String author, String title, int price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void displayCon(){
        System.out.println("Author: " + author + "\r\nTitle: "+ title + "\r\nPrice: " + price);

    }
    public void noPrice(){
        System.out.println("Author: " + author + "\r\nTitle: "+ title);
    }

    static void main() {
        Book Giver = new Book("Lois Lowry","Giver",200);
        Book Dorian= new Book("McBeth","Dorian Gray");
        Giver.displayCon();
        Dorian.noPrice();
    }
}
package com.mycompany.classexcersize;

public class Point{
    int yes;
    double no;
    public Point(int yes){
        this.yes = yes;
    }
    public Point(double no){
        this.no = no;
    }
    public void display(){
        System.out.println("Double: "+ no +"\r\nInt: " + yes);
    }

    public static void main() {
        Point x = new Point(29102);
        Point y = new Point(0.3213);
        x.display();
        y.display();
    }

}

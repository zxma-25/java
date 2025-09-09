package com.mycompany.classexcersize;

import java.awt.*;

public class Car{
    int year;
    String model;
    String brand;
    Color color;
    public Car(String model,String brand,int year,Color color){
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.color = color;

    }
    public void Val(){
        if (model == null ){
            model = "default";

        } else if (brand == null){
            brand = "Unknown";
        } else if (year == 0){
            year = 2000;

        } else if ( color == null){
            color = new Color(250,250,250);
        } else {
            System.out.println(
            "Brand: " + brand +
            "\r\nModel: "+ model +
            "\r\nMake: "+year+
            "\r\nColor: "+ color.toString()
            );
        }
    }

    static void main() {
        Car LC50 = new Car("LC500","Lexus",2023,Color.red);
        LC50.Val();
    }

}

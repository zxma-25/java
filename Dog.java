package com.mycompany.classexcersize;

import java.awt.Color;
public class Dog {
    String name;
    Color color;

    public Dog(String name, Color color ){
        this.name = name;
        this.color = color;



    }

    public void DisplayDogs() {
        System.out.println("Name: "+ name + "Color: " + color);

    }

    public static void main() {
        Dog Bob = new Dog("Bob",Color.blue);
        Bob.DisplayDogs();
    }


}







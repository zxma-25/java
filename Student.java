package com.mycompany.classexcersize;

public class Student{
    String name;
    int StudentID;
    int grade;

    public Student(String name, int StudentID, int grade){
        this.name= name;
        this.StudentID = StudentID;
        this.grade = grade;
    }
    public Student(){
        
    }
    public void StudentDetails(){
        System.out.println("Name: " + name + "\r\nStudentID: " + StudentID + "\r\nGrade: "+ grade);
    }

    static void main() {
        Student Frank = new Student("Frank",392735,12);
        Frank.StudentDetails();

    }
}

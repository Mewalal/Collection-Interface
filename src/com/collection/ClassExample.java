package com.collection;

//Class 1: Student
class Student {
 int id;
 String name;

 // Constructor
 Student(int id, String name) {
     this.id = id;      // 'this' current object ka variable refer karta hai
     this.name = name;
 }

 void display() {
     System.out.println("Student ID: " + this.id + ", Name: " + this.name); // this = s1 ka id and s1 ka name
 }
}

//Class 2: Teacher
class Teacher {
 int id;
 String name;

 // Constructor
 Teacher(int id, String name) {
     this.id = id;      // yahan 'this' Teacher class ke current object ko refer karega
     this.name = name;
 }

 void display() {
     System.out.println("Teacher ID: " + this.id + ", Name: " + this.name); //this == s2 ka id aur s2 ka name
 }
}

//Main class
public class ClassExample {
 public static void main(String[] args) {

     // Student object bana rahe hain
     Student s1 = new Student(101, "Ajay");
     Student s2 = new Student(102, "Rahul");


     Teacher t1 = new Teacher(201, "Pradeep");
     Teacher t2 = new Teacher(202, "Neha");


     s1.display();
     s2.display();
     t1.display();
     t2.display();
 }
}


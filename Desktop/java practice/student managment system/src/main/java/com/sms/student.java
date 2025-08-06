package com.sms;

public class student {
     int id;
     String name;
     int age;
     String course;
     
     student(int id,String name,int age,String course){
    	 this.id=id;
    	 this.name=name;
    	 this.age=age;
    	 this.course=course;
     }
     //display the details
     void display() {
    	 System.out.println("Id:"+id+", name :"+name+",age:"+age+", course:"+course);
     }
}

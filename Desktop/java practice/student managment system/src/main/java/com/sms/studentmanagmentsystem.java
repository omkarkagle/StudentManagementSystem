package com.sms;
import java.util.*;


public class studentmanagmentsystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan =new Scanner(System.in);
		ArrayList<student> students=new ArrayList<>();
        int choice;
        
        do {
        	System.out.println("\n----Student Managment System----");
        	System.out.println("1.add student");
        	System.out.println("2.view students");
        	System.out.println("3.search student");
        	System.out.println("4.update student");
        	System.out.println("5.delete student");
        	System.out.println("6.exit");
        	System.out.println("Enter your choice");
        	choice=scan.nextInt();
        	
        	switch(choice){
        	case 1:
        		System.out.println("enter a student id");
        		int id=scan.nextInt();
        		scan.nextLine();
        		System.out.println("enter a name");
        		String name=scan.nextLine();
        		System.out.println("enter a age");
        		int age=scan.nextInt();
        		scan.nextLine();
        		System.out.println("enter a course");
        		String course=scan.nextLine();
        		
        		students.add(new student(id,name,age,course));
        		System.out.println("Student Added Successfully");
        		break;
        	
        	case 2:
        		System.out.println("\n --- List of Students ---");
        		for(student s:students) {
        			s.display();
        		}
        		
        	case 3:
        		System.out.println("enter id to search student ");
        		int searchid=scan.nextInt();
        		boolean flag=false;
        		
        		for(student s:students) {
        			if(s.id==searchid) {
        				s.display();
        				flag=true;
        				break;
        			}
        		}
        		if(!flag)System.out.println("student not found ");
        		break;
        		
        	case 4:
                System.out.print("Enter ID to update: ");
                int updateId = scan.nextInt();
                scan.nextLine();
                for (student s : students) {
                    if (s.id == updateId) {
                        System.out.print("Enter new Name: ");
                        s.name = scan.nextLine();
                        System.out.print("Enter new Age: ");
                        s.age = scan.nextInt();
                        scan.nextLine();
                        System.out.print("Enter new Course: ");
                        s.course = scan.nextLine();
                        System.out.println("Student updated successfully!");
                        break;
                    }
                }
                break;
        	case 5:
                System.out.print("Enter ID to delete: ");
                int deleteId = scan.nextInt();
                students.removeIf(s -> s.id == deleteId);
                System.out.println("Student deleted successfully!");
                break;

            case 6:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid choice!");
        }   
        		
        	}
        	
        while (choice != 6);
	}

}

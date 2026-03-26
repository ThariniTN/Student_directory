package com.wipro.hr.ems;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
public class StudentDirectory {

    private static List<Student> studentList;
	public static void main(String[] args) {
		studentList = StudentLoad.load();

        Scanner sc = new Scanner(System.in);
        String choice = "";

        do {
            System.out.println("1.Add Student");
            System.out.println("2.Search Student");
            System.out.println("3.Display All");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");

            choice = sc.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Enter Roll No:");
                    int roll = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Name:");
                    String name = sc.nextLine();

                    Student s = new Student(roll, name);
                    studentList.add(s);

                    System.out.println("Student added");
                    break;

                case "2":
                    System.out.println("Enter Roll No to search:");
                    int searchRoll = Integer.parseInt(sc.nextLine());

                    boolean found = false;

                    for (Student st : studentList) {
                        if (st.getrollno() == searchRoll) {
                            System.out.println(st);
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found");

                    break;

                case "3":
                    System.out.println(" All Students");

                    if (studentList.isEmpty()) {
                        System.out.println("No students available");
                    } else {
                        for (Student st : studentList) {
                            System.out.println(st);
                        }
                    }
                    break;

                case "4":
                    System.out.println("Enter Roll No to delete:");
                    int deleteRoll = Integer.parseInt(sc.nextLine());

                    Iterator<Student> it = studentList.iterator();
                    boolean deleted = false;

                    while (it.hasNext()) {
                        Student st = it.next();
                        if (st.getrollno() == deleteRoll) {
                            it.remove();
                            deleted = true;
                            break;
                        }
                    }

                    if (deleted)
                        System.out.println("Student deleted");
                    else
                        System.out.println("Student not found");

                    break;

                case "5":
                    StudentSave.save(studentList);
                    System.out.println("Exiting application");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (!choice.equals("5"));

        sc.close();
    }
	

}

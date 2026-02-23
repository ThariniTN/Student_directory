package com.wipro.hr.io;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

import com.wipro.hr.ems.Student;
public class StudentLoad {
	   private static final String file_name = "students.ser";

	    public static List<Student> load() {

	        File file = new File(file_name);

	        if (!file.exists())
	            return new ArrayList<>();

	        try (ObjectInputStream is =
	                     new ObjectInputStream(new FileInputStream(file_name))) {

	            return (List<Student>) is.readObject();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return new ArrayList<>();
	    }
}

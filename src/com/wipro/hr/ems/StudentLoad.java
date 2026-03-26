package com.wipro.hr.ems;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;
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

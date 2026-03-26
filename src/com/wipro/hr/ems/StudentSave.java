package com.wipro.hr.ems;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;
public class StudentSave {
    private static final String file_name = "students.ser";

    public static void save(List<Student> list) {

        try (ObjectOutputStream os =
                     new ObjectOutputStream(new FileOutputStream(file_name))) {

            os.writeObject(list);
            System.out.println("Data saved successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

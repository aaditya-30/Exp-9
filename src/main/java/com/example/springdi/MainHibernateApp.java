package com.example.springdi;

import java.util.List;

public class MainHibernateApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // CREATE
        StudentEntity s1 = new StudentEntity("Aarav", "aarav@example.com", "Spring Framework");
        dao.saveStudent(s1);

        // READ
        List<StudentEntity> students = dao.getAllStudents();
        System.out.println("\nAll Students:");
        students.forEach(System.out::println);

        // UPDATE
        if (!students.isEmpty()) {
            StudentEntity first = students.get(0);
            first.setCourse("Hibernate ORM");
            dao.updateStudent(first);
            System.out.println("\nAfter Update:");
            dao.getAllStudents().forEach(System.out::println);
        }

        // DELETE
        if (!students.isEmpty()) {
            int deleteId = students.get(0).getId();
            dao.deleteStudent(deleteId);
            System.out.println("\nAfter Delete:");
            dao.getAllStudents().forEach(System.out::println);
        }

        HibernateUtil.shutdown();
    }
}

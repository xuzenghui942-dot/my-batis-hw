package com.assignment.student;

import java.util.List;

public interface StudentService {
    void insertStudent(Student s);

    Student getStudentByRollNumber(int rollNo);

    List<Student> getAllStudents();

    void updateStudent(Student s);

    void deleteStudent(int id);
}

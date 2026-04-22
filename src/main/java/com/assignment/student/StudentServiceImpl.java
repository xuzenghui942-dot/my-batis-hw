package com.assignment.student;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final List<Student> students = new ArrayList<>();
    private int nextRollNo = 1;

    @Override
    public void insertStudent(Student s) {
        if (s.getRollNo() <= 0) {
            s.setRollNo(nextRollNo);
        }
        nextRollNo = Math.max(nextRollNo, s.getRollNo() + 1);
        students.add(s);
    }

    @Override
    public Student getStudentByRollNumber(int rollNo) {
        for (Student student : students) {
            if (student.getRollNo() == rollNo) {
                return student;
            }
        }
        return null;
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    @Override
    public void updateStudent(Student s) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRollNo() == s.getRollNo()) {
                students.set(i, s);
                return;
            }
        }
    }

    @Override
    public void deleteStudent(int id) {
        students.removeIf(student -> student.getRollNo() == id);
    }
}

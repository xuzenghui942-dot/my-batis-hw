package com.assignment.student;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class StudentServiceImplTest {

    @Test
    void insertStudentAssignsRollNumberAndAllowsLookup() {
        StudentService service = new StudentServiceImpl();
        Student student = new Student("John", "Delhi", LocalDate.of(2000, 1, 1), "A", "MALE");

        service.insertStudent(student);

        assertEquals(1, student.getRollNo());
        Student found = service.getStudentByRollNumber(1);
        assertNotNull(found);
        assertEquals("John", found.getName());
    }

    @Test
    void getAllStudentsReturnsAllStudentsInInsertionOrder() {
        StudentService service = new StudentServiceImpl();
        service.insertStudent(new Student("John", "Delhi", LocalDate.of(2000, 1, 1), "A", "MALE"));
        service.insertStudent(new Student("Jackie", "Shihezi", LocalDate.of(2004, 7, 19), "A", "FEMALE"));

        List<Student> students = service.getAllStudents();

        assertEquals(2, students.size());
        assertEquals("John", students.get(0).getName());
        assertEquals("Jackie", students.get(1).getName());
    }

    @Test
    void updateStudentReplacesMatchingRollNumber() {
        StudentService service = new StudentServiceImpl();
        service.insertStudent(new Student("Jackie", "Shihezi", LocalDate.of(2004, 7, 19), "A", "FEMALE"));

        service.updateStudent(new Student(1, "Jack Ma", "Urumqi", LocalDate.of(2005, 3, 14), "A+", "MALE"));

        Student updated = service.getStudentByRollNumber(1);
        assertNotNull(updated);
        assertEquals("Jack Ma", updated.getName());
        assertEquals("Urumqi", updated.getAddress());
        assertEquals(LocalDate.of(2005, 3, 14), updated.getDob());
        assertEquals("A+", updated.getGrade());
        assertEquals("MALE", updated.getGender());
    }

    @Test
    void deleteStudentRemovesMatchingRollNumber() {
        StudentService service = new StudentServiceImpl();
        service.insertStudent(new Student("John", "Delhi", LocalDate.of(2000, 1, 1), "A", "MALE"));
        service.insertStudent(new Student("Jackie", "Shihezi", LocalDate.of(2004, 7, 19), "A", "FEMALE"));

        service.deleteStudent(1);

        assertNull(service.getStudentByRollNumber(1));
        assertEquals(1, service.getAllStudents().size());
        assertEquals(2, service.getAllStudents().get(0).getRollNo());
    }
}

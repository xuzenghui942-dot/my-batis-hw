package com.assignment.student;

import java.time.LocalDate;
import java.util.Objects;

public class Student {
    private int rollNo;
    private String name;
    private String address;
    private LocalDate dob;
    private String grade;
    private String gender;

    public Student() {
    }

    public Student(String name, String address, LocalDate dob, String grade, String gender) {
        this(0, name, address, dob, grade, gender);
    }

    public Student(int rollNo, String name, String address, LocalDate dob, String grade, String gender) {
        this.rollNo = rollNo;
        this.name = Objects.requireNonNull(name, "name");
        this.address = Objects.requireNonNull(address, "address");
        this.dob = Objects.requireNonNull(dob, "dob");
        this.grade = Objects.requireNonNull(grade, "grade");
        this.gender = normalizeGender(gender);
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = Objects.requireNonNull(address, "address");
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = Objects.requireNonNull(dob, "dob");
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = Objects.requireNonNull(grade, "grade");
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = normalizeGender(gender);
    }

    private static String normalizeGender(String value) {
        return Objects.requireNonNull(value, "gender").trim().toUpperCase();
    }
}

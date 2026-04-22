package com.assignment.student;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void menuPrintsExpectedAssignmentOptions() {
        String output = runProgram("5" + System.lineSeparator());

        assertTrue(output.contains("===== STUDENT MANAGEMENT SYSTEM ====="));
        assertTrue(output.contains("1. Add Student"));
        assertTrue(output.contains("2. View All Students"));
        assertTrue(output.contains("3. Update Student"));
        assertTrue(output.contains("4. Delete Student"));
        assertTrue(output.contains("5. Exit"));
    }

    @Test
    void programSupportsAddViewUpdateAndDeleteFlow() {
        String input = String.join(System.lineSeparator(),
                "1",
                "Jackie",
                "Shihezi",
                "2004-07-19",
                "A",
                "female",
                "",
                "2",
                "",
                "3",
                "1",
                "Jack Ma",
                "Urumqi",
                "2005-03-14",
                "A+",
                "Male",
                "",
                "2",
                "",
                "4",
                "1",
                "",
                "5",
                "");

        String output = runProgram(input);

        assertTrue(output.contains("Student Added!"));
        assertTrue(output.contains("Jackie"));
        assertTrue(output.contains("Student Updated!"));
        assertTrue(output.contains("Jack Ma"));
        assertTrue(output.contains("Student Deleted!"));
    }

    private String runProgram(String input) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8);
        Main program = new Main(new StudentServiceImpl(), new Scanner(input), out);

        program.run();

        return bytes.toString(StandardCharsets.UTF_8);
    }
}

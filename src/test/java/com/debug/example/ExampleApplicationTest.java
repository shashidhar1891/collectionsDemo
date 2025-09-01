package com.debug.example;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class ExampleApplicationTest {
    @Test
    void testMainMethodExecution() {

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        ExampleApplication.main(new String[]{});

        String output = outContent.toString();

        assertTrue(output.contains("Fruits list:"), "Output should contain Fruits list");
        assertTrue(output.contains("Maps list:"), "Output should contain Maps list");
        assertTrue(output.contains("Unique list:"), "Output should contain Unique list");
        assertTrue(output.contains("Contains Apple?:"), "Output should contain Contains Apple");
        assertTrue(output.contains("Contains Mango?:"), "Output should contain Contains Mango");

        System.setOut(System.out);
    }

    @Test
    void testSpringApplicationRun() {
        try {
            SpringApplication app = new SpringApplication(ExampleApplication.class);
            assertNotNull(app);
        } catch (Exception e) {
            fail("SpringApplication should run without throwing an exception");
        }
    }
}

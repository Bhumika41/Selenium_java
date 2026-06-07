package com.junitexample;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Sample {

    @BeforeAll
    static void beforeAllMethod() {
        System.out.println("BeforeAll - runs once before all test methods");
    }

    @BeforeEach
    void beforeEachMethod() {
        System.out.println("BeforeEach - runs before each test method");
    }

    @Test
    void testEx1() {
        System.out.println("Test1 - runs for every test case");
    }

    @Test
    void testEx2() {
        System.out.println("Test2 - runs for every test case");
    }

    @Test
    void testEx3() {
        System.out.println("Test3 - runs for every test case");
    }

    @AfterEach
    void afterEachMethod() {
        System.out.println("AfterEach - runs after each test method");
    }

    @AfterAll
    static void afterAllMethod() {
        System.out.println("AfterAll - runs once after all test methods");
    }
}
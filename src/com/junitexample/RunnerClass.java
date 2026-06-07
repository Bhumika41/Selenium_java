package com.junitexample;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    LoginTestCaseTwo.class,
    LoginTestCasesWithJunit.class})
public class RunnerClass {
  
}
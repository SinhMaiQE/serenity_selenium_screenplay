package com.saucedemo;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Entry point for the Cucumber acceptance suite on the JUnit 5 platform.
 * Run by maven-failsafe ({@code mvn verify}). Glue, plugins and parallelism
 * are configured in {@code src/test/resources/junit-platform.properties}.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class CucumberTestSuite {
}

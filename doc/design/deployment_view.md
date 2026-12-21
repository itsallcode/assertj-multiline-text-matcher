# Deployment View

The Maven build produces a Java library JAR consumed in the test process alongside AssertJ Core. The library targets Java 17 or later. Hamcrest is scoped to tests and is not a runtime dependency. The source and Javadoc plugins and publishing profile define the existing packaging and release setup. There is no separate runtime service.

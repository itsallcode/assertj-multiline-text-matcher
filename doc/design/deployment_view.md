# Deployment View

The current project builds a Java library JAR with Maven, consumed in the test process alongside its framework dependencies. The source and Javadoc plugins and the publishing profile describe the existing release setup. There is no separate runtime service or deployment node in the matcher implementation.

The migration targets a Java 17-or-later runtime and an AssertJ consumer. Publication coordinates and release configuration in the copied `pom.xml` still identify the Hamcrest project and must be adapted during implementation; this draft does not prescribe new coordinates.

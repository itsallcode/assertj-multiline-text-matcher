# AssertJ Multiline Text Matcher

This library provides an AssertJ condition that compares multiline text exactly and reports readable line-by-line differences.
It requires Java 17 or later.

## Usage

```java
import static org.assertj.core.api.Assertions.assertThat;
import static org.itsallcode.matcher.MultilineTextMatcher.equalToLines;

assertThat("foo" + System.lineSeparator() + "bar").is(equalToLines("foo", "bar"));
```

`equalToLines` joins expected lines with the platform line separator.
To provide the expected text with explicit line endings, use `new MultilineTextMatcher(expectedText)`.
Comparison includes line endings; failure diagnostics show line counts, mark different and extra lines, and render CR, LF, and tab as visible symbols. CRLF counts as one line ending.

The matcher is an AssertJ `Condition<String>`.
Its description reflects the most recent comparison, so create a separate condition for each concurrent assertion.

## Information for Developers

* [Developer Guide](doc/developer_guide/developer_guide.md)

## Dependencies

## Runtime Dependencies

The AssertJ Multiline Text Matcher requires Java 17 or later and AssertJ Core.

## Test Dependencies

### Test Dependencies

| Dependency                                                                          | Purpose                                                | License                          |
|-------------------------------------------------------------------------------------|--------------------------------------------------------|----------------------------------|
| [Apache Maven](https://maven.apache.org/)                                           | Build tool                                             | Apache License 2.0               |
| [Java Hamcrest](http://hamcrest.org/JavaHamcrest/)                                  | Existing unit test assertions                          | BSD License                      |
| [JUnit](https://junit.org/junit5)                                                   | Unit testing framework                                 | Eclipse Public License 1.0       |

### Maven Plug-ins

| Plug-in                                                                             | Purpose                                                | License                          |
|-------------------------------------------------------------------------------------|--------------------------------------------------------|----------------------------------|
| [License Maven Plugin](https://www.mojohaus.org/license-maven-plugin/)              | Adding license information to source files             | LGPL3                            |
| [Maven Compiler Plugin](https://maven.apache.org/plugins/maven-compiler-plugin/)    | Setting required Java version                          | Apache License 2.0               |
| [Maven Enforcer Plugin](http://maven.apache.org/enforcer/maven-enforcer-plugin/)    | Controlling environment constants                      | Apache License 2.0               |
| [Maven Failsafe Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)   | Integration testing                                    | Apache License 2.0               |
| [Maven Jacoco Plugin](https://www.eclemma.org/jacoco/trunk/doc/maven.html)          | Code coverage metering                                 | Eclipse Public License 2.0       |
| [Maven Javadoc Plugin](https://maven.apache.org/plugins/maven-javadoc-plugin)       | Create JAR archive with Javadoc                        | Apache License 2.0               |
| [Maven Source Plugin](http://maven.apache.org/plugins/maven-source-plugin/)         | Create JAR archive with source code                    | Apache License 2.0               |
| [Maven Surefire Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)   | Unit testing                                           | Apache License 2.0               |
| [OSS Index Maven Plugin](https://sonatype.github.io/ossindex-maven/maven-plugin/)   | Checking Dependencies Vulnerability                    | ASL2                             |
| [Versions Maven Plugin](https://www.mojohaus.org/versions-maven-plugin/)            | Checking if dependencies updates are available         | Apache License 2.0               |

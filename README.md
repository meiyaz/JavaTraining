# JavaTraining - Student Roadmap

This repository is organized for easy classroom progression.

## Folder Structure

- `CoreJava` - plain Java fundamentals
- `AdvancedJava` - advanced Java topics (plain Java + selected Maven projects)
- `Collections` - collections framework topics, streams, collectors, and interview follow-ups (plain Java)
- `Database` - plain JDBC and plain Hibernate modules (Maven projects)
- `DSA` - problem solving and algorithm practice (plain Java)
- `SpringBoot` - Spring Boot modules (Maven projects)
- `UnitTests` - test/demo scripts for classroom usage
- `BuildTools` - Maven, Gradle, Ant, and Bazel build tool modules
  Each build tool module now includes a small external dependency example.
- `DesignPatterns` - plain Java design pattern examples

## Start Order (One by One)

### Step 1: Basics First
1. `CoreJava/1-java-basics`
2. `CoreJava/2-oop-concepts`
3. `Collections/collections-framework`
4. `Collections/streams-functional`

### Step 2: Intermediate Java
5. `AdvancedJava/4-exception-handling`
6. `AdvancedJava/5-multithreading`
7. `AdvancedJava/4-reflection-generics`
8. `DesignPatterns`
9. `DSA`

### Step 3: Project/Framework Track
10. `BuildTools/1-maven-tutorial`
11. `BuildTools/2-gradle-tutorial`
12. `BuildTools/3-ant-tutorial`
13. `BuildTools/4-bazel-intro`
14. `Database/1-jdbc-training`
15. `Database/jpa-hibernate`
16. `AdvancedJava/1-servlets`
17. `AdvancedJava/5-java-ee`
18. `SpringBoot/1-spring-boot-basics`
19. `SpringBoot/2-rest-apis`
20. `SpringBoot/spring-data-jpa`
21. `SpringBoot/4-spring-web`
22. `SpringBoot/5-spring-security`
23. `SpringBoot/6-spring-boot-advanced`

## How Students Run Code

### Plain Java folders
Run directly from IDE (`main` method) or terminal:

```bash
javac -d out src/main/java/**/*.java
java -cp out <fully-qualified-class-name>
```

### Maven project folders
From repository root:

```bash
mvn validate
mvn clean install
mvn -pl SpringBoot/1-spring-boot-basics spring-boot:run
```

### Other build tool folders
Run from the tool folder itself:

```bash
ant run
bazel run //src/main/java/training/bazel:bazel_app
```

## Notes

- Root `pom.xml` includes only modules where project setup is required.
- `BuildTools/3-ant-tutorial` and `BuildTools/4-bazel-intro` are standalone examples, not Maven reactor modules.
- `DesignPatterns` is maintained as plain Java examples.
- `Collections` is organized by topic folders such as lists, sets, maps, queues, ordering, iterators, utilities, collectors, and interview follow-ups.
- `Database/jpa-hibernate` is plain Hibernate ORM. Spring Data JPA is covered separately in `SpringBoot/spring-data-jpa`.
- If a module has no code yet, use it as scaffold for classroom exercises.


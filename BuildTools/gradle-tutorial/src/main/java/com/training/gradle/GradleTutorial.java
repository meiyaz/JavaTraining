package com.training.gradle;

import org.apache.commons.lang3.StringUtils;

/**
 * Gradle Tutorial - Modern build tool for Java
 */
public class GradleTutorial {

    public static void main(String[] args) {
        System.out.println("=== Gradle Tutorial ===\n");
        
        System.out.println("Initialize Gradle:");
        System.out.println("gradle init --type java-application");
        
        System.out.println("\nbuild.gradle structure:");
        System.out.println("plugins { }");
        System.out.println("repositories { }");
        System.out.println("dependencies { }");
        System.out.println("tasks { }");
        
        System.out.println("\nKey Advantages over Maven:");
        System.out.println("- Groovy/Kotlin DSL (more flexible)");
        System.out.println("- Faster build times");
        System.out.println("- Incremental builds");
        System.out.println("- Better dependency management");
        System.out.println("- Custom task definition");
        
        System.out.println("\nCommon Gradle Commands:");
        System.out.println("gradle build - Build project");
        System.out.println("gradle test - Run tests");
        System.out.println("gradle jar - Create JAR");
        System.out.println("gradle run - Run application");
        System.out.println("gradle clean - Remove build");
        System.out.println("gradle tasks - List all tasks");
        System.out.println("\nDependency demo:");
        System.out.println(StringUtils.capitalize("gradle dependency loaded"));
        
        System.out.println("\nDependency Configuration:");
        System.out.println("dependencies {");
        System.out.println("  implementation 'group:module:version'");
        System.out.println("  testImplementation 'junit:junit:4.13'");
        System.out.println("  compileOnly 'javax.servlet:javax.servlet-api'");
        System.out.println("}");
    }
}

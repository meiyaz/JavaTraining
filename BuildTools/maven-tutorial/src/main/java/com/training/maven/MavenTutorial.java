package com.training.maven;

import org.apache.commons.lang3.StringUtils;

/**
 * Maven Tutorial - Build automation tool for Java
 */
public class MavenTutorial {

    public static void main(String[] args) {
        System.out.println("=== Maven Tutorial ===\n");
        
        System.out.println("POM.xml Structure:");
        System.out.println("- modelVersion: 4.0.0");
        System.out.println("- groupId: com.yourcompany");
        System.out.println("- artifactId: project-name");
        System.out.println("- version: 1.0-SNAPSHOT");
        
        System.out.println("\nKey Sections:");
        System.out.println("- <properties> - Project properties");
        System.out.println("- <dependencies> - External libraries");
        System.out.println("- <build> - Plugins and configuration");
        System.out.println("- <modules> - Multi-module projects");
        
        System.out.println("\nCommon Commands:");
        System.out.println("mvn clean - Remove build directory");
        System.out.println("mvn compile - Compile source code");
        System.out.println("mvn test - Run unit tests");
        System.out.println("mvn package - Create JAR/WAR");
        System.out.println("mvn install - Install to local repo");
        System.out.println("mvn deploy - Deploy to remote repo");
        
        System.out.println("\nLifecycle Phases:");
        System.out.println("validate -> compile -> test -> package -> install -> deploy");
        System.out.println("\nDependency demo:");
        System.out.println("- commons-lang3 loaded -> " + StringUtils.capitalize("maven dependency"));
        
        System.out.println("\nBuild Section:");
        System.out.println("<build>");
        System.out.println("  <plugins>");
        System.out.println("    <plugin>compiler</plugin>");
        System.out.println("    <plugin>surefire (testing)</plugin>");
        System.out.println("    <plugin>jar/war</plugin>");
        System.out.println("  </plugins>");
        System.out.println("</build>");
    }
}

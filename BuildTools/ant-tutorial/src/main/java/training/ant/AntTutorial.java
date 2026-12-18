package training.ant;

import org.apache.commons.lang3.StringUtils;

public class AntTutorial {

    public static void main(String[] args) {
        System.out.println("=== Ant Tutorial ===");
        System.out.println("Build targets usually map to clean, compile, jar, and run.");
        System.out.println("Ant is XML-based and gives explicit control over each build step.");
        System.out.println("Dependency demo: " + StringUtils.capitalize("ant dependency loaded"));
    }
}

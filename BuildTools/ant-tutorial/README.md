# Ant Tutorial

This module demonstrates a simple Ant build flow for Java.

Useful commands:

```bash
ant resolve
ant compile
ant run
ant jar
ant clean
```

What students should notice:
- Ant is task-based, not lifecycle-based.
- You define each build step manually in `build.xml`.
- Dependency resolution here is handled by Ivy via `ivy.xml`.
- It is useful for understanding what Maven and Gradle automate.

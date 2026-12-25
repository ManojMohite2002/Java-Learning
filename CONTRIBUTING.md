# Add a lesson

1. Choose a stable number from the [roadmap](ROADMAP.md). Keep existing links intact.
2. Add a module folder containing a [lesson](templates/topic.md), one uniquely named Java class with a main method and expected.txt. Use deterministic output and no package declaration for these single-file exercises.
3. For interactive examples use projects instead, with a [project guide](templates/project.md) and tests in tests/ProjectChecks.java.
4. Run `java scripts/Check.java`. Update the index, counts and roadmap. Keep personal data, compiled files and credentials out of commits.

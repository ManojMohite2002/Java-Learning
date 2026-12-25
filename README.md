![Java Learning by Manoj Mohite](assets/banners/java.svg)

<div align="center">

[![Checks](https://github.com/ManojMohite2002/Java-Learning/actions/workflows/java.yml/badge.svg)](https://github.com/ManojMohite2002/Java-Learning/actions/workflows/java.yml) &nbsp; **Java 17 / JVM** &nbsp; · &nbsp; [**Explore the expanded guide →**](GUIDE.md)

</div>

<div align="center">

**20 runnable lessons** &nbsp; / &nbsp; **6 projects** &nbsp; / &nbsp; **21 project checks**

[Exercises](exercises/README.md) · [Roadmap](ROADMAP.md) · [Quick reference](resources/README.md) · [Add a lesson](CONTRIBUTING.md)

</div>

## Start in two minutes

Use a JDK 17 installation with both `java` and `javac` on your path. Run these commands from the repository root. No external libraries are required.

```sh
java modules/01-java-fundamentals/Units.java
java scripts/Check.java
```

The first example splits 347 cents into whole dollars and change. The second compiles the collection, compares twenty examples with their expected output and runs the project tests.

## Learning path

[All 20 modules](ROADMAP.md) · Six suggested starting points follow.

Choose a question, predict the result, then open the lesson to check your reasoning. Module numbers follow the [full curriculum](ROADMAP.md).

| Module | Topic | What you will do |
| :-- | :-- | :-- |
| 01 | [Whole units](modules/01-java-fundamentals/README.md) | Convert 347 cents into dollars and leftover cents. |
| 02 | [Range checks](modules/02-control-flow/README.md) | Decide which guesses should cost a turn. |
| 03 | [Methods and return values](modules/03-methods-and-recursion/README.md) | Separate a comparison from console input. |
| 04 | [Array traversal](modules/04-arrays/README.md) | Count occupied slots after a book has been issued. |
| 06 | [Encapsulation](modules/06-object-oriented-programming/README.md) | Make a second checkout fail without exposing a writable flag. |
| 11 | [Sets and uniqueness](modules/11-collections-framework/README.md) | Reject duplicate book titles while retaining insertion order. |

## Project lab

These are new implementations of three earlier Java exercises. [Explore the reservation, examination and Swing projects](GUIDE.md).

| Project | Concept | Edge case |
| --- | --- | --- |
| [Number guessing](projects/number-guessing/README.md) | Loops and methods | Can the game ever choose 100? |
| [Library checkout](projects/library/README.md) | Objects and sets | Can two people borrow the same copy? |
| [ATM simulator](projects/atm/README.md) | Validation and transaction history | What if the recipient cannot hold the transfer? |

```mermaid
flowchart LR
 A[Whole units] --> B[ATM]
 C[Range checks] --> D[Guessing game]
 E[Methods] --> D
 F[Arrays] --> G[Sets]
 G --> H[Library]
 I[Encapsulation] --> H
 I --> B
```

[Review the test cases](tests/ProjectChecks.java) · [See the verification script](scripts/Check.java)

## Learning library

[Spring Framework Learning](https://github.com/ManojMohite2002/Spring-Framework-Learning) · [Web Development Learning](https://github.com/ManojMohite2002/Web-Development-Learning) · [JavaScript Mini Projects](https://github.com/ManojMohite2002/JavaScript-Mini-Projects) · [SQL Learning](https://github.com/ManojMohite2002/SQL-Learning) · [Computer Science Fundamentals](https://github.com/ManojMohite2002/Computer-Science-Fundamentals)

[Manoj Mohite](https://github.com/ManojMohite2002) · [NetSuite field notes](https://github.com/ManojMohite2002/NetSuite-Learning)

### Credits and reuse

This collection contains AI-assisted teaching examples and exercises revisiting earlier personal projects. It uses fictional scenarios. The [MIT License](LICENSE-CODE.txt) applies to original source code, tests and scripts only. Standalone lessons, prose, datasets and artwork are excluded. Dependencies retain their own licenses.

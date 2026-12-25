![Java Learning by Manoj Mohite](assets/banners/java.svg)

<div align="center">

**6 runnable lessons** &nbsp; / &nbsp; **3 console projects** &nbsp; / &nbsp; **21 project checks**

[Exercises](exercises/README.md) · [Roadmap](ROADMAP.md) · [Quick reference](resources/README.md) · [Add a lesson](CONTRIBUTING.md)

</div>

## Start in two minutes

Use a JDK 17 installation with both `java` and `javac` on your path. Run these commands from the repository root. No external libraries are required.

```sh
java modules/01-java-fundamentals/Units.java
java scripts/Check.java
```

The first example splits 347 cents into whole dollars and change. The second compiles the collection, compares six examples with their expected output and runs the project tests.

## Learning path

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

These are new implementations of three earlier Java exercises. Each project links to its original repository and explains what changed.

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

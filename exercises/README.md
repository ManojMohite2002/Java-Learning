# Practice lab

[Home](../README.md) · Run `java scripts/Check.java` after each change.

### Beginner · Boundaries
Write a table of inputs for 0, 1, 100 and 101. Predict which guesses the game accepts. Compare your answers with the [game checks](../tests/ProjectChecks.java).

### Intermediate · Borrowing
Draw the available titles after adding Java twice, issuing it and returning it twice. Explain the result with the [two sets](../projects/library/Library.java).

### Challenge · Failed transfers
Start with 500 cents and a recipient at the maximum long value. Predict both balances after a one-cent transfer. Find the operation that prevents a partial transfer in [Atm.java](../projects/atm/Atm.java).

<details>
<summary>Answer key</summary>

Only 1 and 100 are valid. The shelf goes from [Java] to [Java], then [], [Java], [Java]. Both balances stay unchanged because Math.addExact checks the recipient balance before withdrawal.

</details>

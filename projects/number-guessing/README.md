[Java Learning](../../README.md) / Project lab

# Number guessing game

Use the **Higher** and **Lower** hints to find a number from 1 through 100 in ten attempts. Try 50 first. Blank input and out-of-range guesses cost no turns.

```sh
java projects/number-guessing/NumberGuessingGame.java
```

### Design decision

The original generator could pick zero and never picked 100. Adding one to the random offset includes both endpoints. The hint method can be tested without console input.

### Check your understanding

Try a binary search. Seven guesses are enough because 2⁷ exceeds 100.

[Source](NumberGuessingGame.java) · [Tests](../../tests/ProjectChecks.java)

Append `hard` to the run command for seven attempts. Each remaining attempt including the winning turn earns ten points.

[Java Learning](../../README.md) / 02 · Java 17

# Range checks

Decide which guesses should cost a turn.

### Predict the output

Read [Bounds.java](Bounds.java) and write down what you expect. From the repository root, run

```sh
java modules/02-control-flow/Bounds.java
```

<details>
<summary>Check the result and reasoning</summary>

```text
1
100
```

The guard skips values outside the interval. The endpoints survive because the comparisons are strict.

</details>

### Try a variation

Replace || with &&. Which values print?

<details>
<summary>Solution</summary>

All four. No integer is simultaneously below 1 and above 100.

</details>

[Continue through the lessons](../../README.md#learning-path) · [Project exercises](../../exercises/README.md)

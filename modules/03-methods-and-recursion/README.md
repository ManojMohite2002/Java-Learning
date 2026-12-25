[Java Learning](../../README.md) / 03 · Java 17

# Methods and return values

Separate a comparison from console input.

### Predict the output

Read [Hints.java](Hints.java) and write down what you expect. From the repository root, run

```sh
java modules/03-methods-and-recursion/Hints.java
```

<details>
<summary>Check the result and reasoning</summary>

```text
Higher
```

A return ends this call immediately. The second comparison runs only when the guess differs from the answer.

</details>

### Try a variation

Swap the arguments, then pass 42 twice.

<details>
<summary>Solution</summary>

Lower, then Correct. Swapping positions changes which number is the guess.

</details>

[Continue through the lessons](../../README.md#learning-path) · [Project exercises](../../exercises/README.md)

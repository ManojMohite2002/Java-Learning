[Java Learning](../../README.md) / 01 · Java 17

# Whole units

Convert 347 cents into dollars and leftover cents.

### Predict the output

Read [Units.java](Units.java) and write down what you expect. From the repository root, run

```sh
java modules/01-java-fundamentals/Units.java
```

<details>
<summary>Check the result and reasoning</summary>

```text
3 dollars, 47 cents
```

Integer division gives the number of complete groups. The remainder operator gives the units left over. This keeps every cent in the calculation.

</details>

### Try a variation

Try 99 and 100. Why does the dollar amount change at exactly 100?

<details>
<summary>Solution</summary>

0 dollars, 99 cents and 1 dollars, 0 cents. A display layer could handle the singular form.

</details>

[Continue through the lessons](../../README.md#learning-path) · [Project exercises](../../exercises/README.md)

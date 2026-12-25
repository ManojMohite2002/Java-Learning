[Java Learning](../../README.md) / 11 · Java 17

# Sets and uniqueness

Reject duplicate book titles while retaining insertion order.

### Predict the output

Read [Titles.java](Titles.java) and write down what you expect. From the repository root, run

```sh
java modules/11-collections-framework/Titles.java
```

<details>
<summary>Check the result and reasoning</summary>

```text
false
[SQL, Java]
```

Set.add reports whether the set changed. LinkedHashSet also preserves insertion order. Using titles as keys assumes one copy per title.

</details>

### Try a variation

How could two copies of Java coexist?

<details>
<summary>Solution</summary>

Use unique copy IDs as keys and store the title as a value, for example in a LinkedHashMap.

</details>

[Continue through the lessons](../../README.md#learning-path) · [Project exercises](../../exercises/README.md)

[Java Learning](../../README.md) / 04 · Java 17

# Array traversal

Count occupied slots after a book has been issued.

### Predict the output

Read [Shelf.java](Shelf.java) and write down what you expect. From the repository root, run

```sh
java modules/04-arrays/Shelf.java
```

<details>
<summary>Check the result and reasoning</summary>

```text
2
```

The array has three slots even when one is empty. Calling a method on an empty slot would throw a NullPointerException.

</details>

### Try a variation

Change the middle element to an empty string. Is the count still two?

<details>
<summary>Solution</summary>

It becomes three. Check book != null && !book.isBlank() to exclude blank titles.

</details>

[Continue through the lessons](../../README.md#learning-path) · [Project exercises](../../exercises/README.md)

[Java Learning](../../README.md) / 06 · Java 17

# Encapsulation

Make a second checkout fail without exposing a writable flag.

### Predict the output

Read [Ticket.java](Ticket.java) and write down what you expect. From the repository root, run

```sh
java modules/06-object-oriented-programming/Ticket.java
```

<details>
<summary>Check the result and reasoning</summary>

```text
true
false
```

The object owns its state. Only claim can change the flag, and its return value tells the caller whether this request succeeded.

</details>

### Try a variation

Create a second Ticket and claim it. Does the first ticket affect it?

<details>
<summary>Solution</summary>

No. Each instance has its own field. A static field would be shared.

</details>

[Continue through the lessons](../../README.md#learning-path) · [Project exercises](../../exercises/README.md)

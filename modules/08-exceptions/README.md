[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Exception handling

Handle failures at a boundary where you can recover or give useful feedback.

## Worked example

Run from the repository root.

```sh
java modules/08-exceptions/Parsing.java
```

[Source](Parsing.java) · Expected output: `Invalid quantity`

## Try it

What changes for a negative number?

<details><summary>Solution and interview takeaway</summary>

It parses successfully. Validate the range separately.

</details>

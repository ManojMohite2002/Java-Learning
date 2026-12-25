[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Wrapper classes

A wrapper can represent missing data. A primitive cannot hold null.

## Worked example

Run from the repository root.

```sh
java modules/09-wrappers/Boxing.java
```

[Source](Boxing.java) · Expected output: `Missing`

## Try it

Why guard the conversion?

<details><summary>Solution and interview takeaway</summary>

Unboxing null throws NullPointerException. A missing quantity may have a different meaning from zero.

</details>

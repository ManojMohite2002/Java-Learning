[Home](../../README.md) · [Study guide](../../GUIDE.md)

# File handling

The demo creates its own temporary file. The finally block runs even if reading fails.

## Worked example

Run from the repository root.

```sh
java modules/12-files/FileRoundTrip.java
```

[Source](FileRoundTrip.java) · Expected output: `invoice`

## Try it

What should change for a very large file?

<details><summary>Solution and interview takeaway</summary>

Read incrementally through a buffered reader inside try-with-resources.

</details>

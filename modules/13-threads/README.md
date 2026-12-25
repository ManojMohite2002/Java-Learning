[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Multithreading

Atomic increments avoid lost updates. Joining waits for both workers.

## Worked example

Run from the repository root.

```sh
java modules/13-threads/ParallelCount.java
```

[Source](ParallelCount.java) · Expected output: `1000`

## Try it

Would volatile make count++ atomic?

<details><summary>Solution and interview takeaway</summary>

No. A read, addition and write can interleave.

</details>

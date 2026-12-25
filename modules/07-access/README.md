[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Packages and access

A package groups types. A private field stays behind its owning type. Public methods expose the operations callers need.

## Worked example

Run from the repository root.

```sh
java modules/07-access/Access.java
```

[Source](Access.java) · Expected output: `Member`

## Try it

Can another top-level class read the field directly?

<details><summary>Solution and interview takeaway</summary>

No. Use the method. Package-private access, obtained by omitting the modifier, would expose the field to the entire package.

</details>

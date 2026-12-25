[Home](../../README.md) · [Study guide](../../GUIDE.md)

# JDBC row processing

A disconnected row set demonstrates cursor iteration without credentials. A live JDBC query also needs a driver, connection and statement.

## Worked example

Run from the repository root.

```sh
java modules/17-jdbc/RowData.java
```

[Source](RowData.java) · Expected output: `7`

## Try it

How should a query accept an order ID?

<details><summary>Solution and interview takeaway</summary>

Bind it to a PreparedStatement placeholder. Close the connection, statement and result set using try-with-resources.

</details>

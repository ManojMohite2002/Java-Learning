[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Servlet and JSP request flow

This plain Java model demonstrates data passed to a view. A servlet can set a request attribute, forward to a JSP and render escaped text with c:out. This demo does not launch a container.

## Worked example

Run from the repository root.

```sh
java modules/18-web/ViewModel.java
```

[Source](ViewModel.java) · Expected output: `Hello Asha`

## Try it

Does a redirect retain request attributes?

<details><summary>Solution and interview takeaway</summary>

No. It starts a new request, unlike a forward.

</details>

[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Calendar arithmetic

LocalDate handles the calendar without a time zone. Month arithmetic clamps invalid dates.

## Worked example

Run from the repository root.

```sh
java modules/16-dates/MonthEnd.java
```

[Source](MonthEnd.java) · Expected output: `2024-02-29`

## Try it

Does adding another month recover March 31?

<details><summary>Solution and interview takeaway</summary>

No, it yields March 29. Apply a last-day adjustment for month-end rules.

</details>

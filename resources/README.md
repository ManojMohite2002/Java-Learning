# Java 17 quick reference

[Home](../README.md)

| Expression | Use | Watch for |
| --- | --- | --- |
| `n % 100` | Remainder after division | Negative inputs can have negative remainders |
| `Math.addExact(a, b)` | Checked integer addition | Overflow throws ArithmeticException |
| `set.add(value)` | Insert a unique value | Returns false on a duplicate |
| `List.copyOf(entries)` | Unmodifiable snapshot | Elements themselves can still be mutable |

**Interview prompt** · Why keep a separate issued set? Removing a title from the catalog would make a missing book indistinguishable from a borrowed one.

[Java 17 API reference](https://docs.oracle.com/en/java/javase/17/docs/api/)

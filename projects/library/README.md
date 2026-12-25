[Java Learning](../../README.md) / Project lab

# Library checkout

Run the demo to check out Algorithms and return it. The first line lists Java alone. The second restores both books in catalog order.

```sh
java projects/library/Library.java
```

### Design decision

The original array left null slots after a loan. Two sets now track catalog membership and active loans separately. The model supports one copy per exact title.

### Check your understanding

Try issuing the same book twice. The second call should return false.

[Source](Library.java) · [Tests](../../tests/ProjectChecks.java) · [Original private project](https://github.com/ManojMohite2002/LibraryMnagementSystem)

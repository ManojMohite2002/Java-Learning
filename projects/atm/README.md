[Java Learning](../../README.md) / Project lab

# ATM simulator

Type each command on a separate line. Try `deposit 500`, `transfer 200`, `history`, then `quit`. Expect a balance of 300 cents, a recipient balance of 200 and a history of `[500, -200]`.

```sh
java projects/atm/Atm.java
```

### Design decision

This classroom simulation uses whole cents and rejects negative withdrawals, overdrafts and overflow. It is single-threaded and resets on exit. Use fictional values only.

### Check your understanding

Try `withdraw -1` and confirm the history stays unchanged.

[Source](Atm.java) · [Tests](../../tests/ProjectChecks.java) · [Original private project](https://github.com/ManojMohite2002/ATM-Interface)

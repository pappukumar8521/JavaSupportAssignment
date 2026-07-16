# Task 2 Analysis

1. ConcurrentModificationException occurs when a collection is structurally modified while it is being iterated using an Iterator or enhanced for-loop.

2. Most likely code pattern:

for (Transaction t : transactions) {
    if (condition) {
        transactions.remove(t);
    }
}

3. Minimal safe fix:

Iterator<Transaction> it = transactions.iterator();
while (it.hasNext()) {
    Transaction t = it.next();
    if (condition) {
        it.remove();
    }
}

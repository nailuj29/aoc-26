== Day 1: Dusty Shed
Today was pretty easy, with not much to talk about.

=== Part 1
My algorithm was fairly simple: Iterate over the list, filling a `Map` with the counts of each item in the list, then sorting by that count:
```kt
val counts = mutableMapOf<Long, Long>()
for  (item in list) {
    counts[item] = (counts[item] ?: 0) + 1
}

val sorted = counts.toList().sortedBy { it.second }.reversed()
return sorted[0].first * sorted[1].first * sorted[2].first
```

Kotlin's `sortedBy` method sorts in ascending order by default, so I had to reverse the sorted output. Other than that, not much notable with my solution. `Map.toList` returns a `List<Pair<K, V>>`, hence the `.second` and `.first` scattered around the solution.

Total time: *00:05:11*

=== Part 2
Ctrl+C, Ctrl+V, delete `reversed()`, run, submit. I love when I write reusable code.

Delta time: *00:00:30*

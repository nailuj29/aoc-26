== Day 8: Word Pass
Today was the annual "if you do this the naïve way, you'll need terabytes or more of RAM" problem. I did it the naïve way, then struggled for hours on part 2 until I realized that 1-based indexing exists. I ended up writing a generic enough solution to Part 2 that I could refactor away my naïve original solution, but I will discuss it regardless.

=== Part 1
I essentially implemented the exact algorithm in the problem description. The password was then a substring of the expanded string.

```kt
var i = 1
while (seed.length < start + length) {
    val nextStart = i - 1
    val nextEnd = nextStart + i
    val toAdd = seed.subSequence(nextStart, nextEnd).reversed()
    seed += toAdd

    i++
}
```

Total time: *00:05:05*

=== Part 2
This is where the problem transitioned from a string processing problem to a math problem. Unfortunately, I do not have enough RAM to store a 100 trillion-character long string. Thus, I had to do math to determine which character from the seed was needed. By finding the number of expansions of the string, I could fairly easily shorten my search space. An expanded string has length $(n (n + 1))/2 + l_0$ after $n$ passes of the algorithm, where $l_0$ is the length of the seed. This means that the number of passes is equal to $(-1 + sqrt(1 - 4(2l_0 + 2i)))/2$, where $i$ is the *one-based* index into the string we are trying to find. Initially, I applied this formula twice, then ran my naïve solution roughly 200 times, but I did not factor in the index changing, so it did not work. I then made a recursive function which handles the index adjustment as well:
```kt
tailrec fun charAtIndex(seed: String, idx: Long): Char {
    if (idx < seed.length) return seed[idx.toInt()]
    val stepCount = // Formula listed above
    val length = stepCount * (stepCount + 1) / 2 + seed.length - 1
    return charAtIndex(seed, stepCount - (idx - length) - 1)
}
```

I spent multiple hours debugging this, not including having to sleep and attend a lecture. Turns out, zero-based indices are not equivalent to one-based indices. $i - l$ is the index into the expanded portion of the string for the most recent step, so subtracting it (and 1) from $n$ has the effect of "reversing" it.

// Part 2 Sleep+lecture time: 11:20:13
Delta time: *02:06:51*, adjusted for 11:20:13 spent away from computer
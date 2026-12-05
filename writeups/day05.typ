== Day 5: Rhythmic Factory
I've done a lot of Advent of Code now, this is my 6th year doing it. Every year, there's been a problem involving what will undoubetedly take forever if implemented naïvely, without some form of optimization. I implemented this optimization prematurely (and incorrectly)thinking it would help me in part 2, and it cost me a long time.

=== Part 1
This was a fairly simple DFS with a capped depth of 3. Initially, I had memoization running with a set of all "visited" numbers, but because I used a DFS, it could run into a number at a later depth, then need to visit the same number again later at an earlier depth, and see it the cache, thinking it had checked all possible outcomes of that number. In hindsight, this wasn't even necessary, as when I commented out the cache check after some rubber duck debugging, it had a completely reasonable runtime.

Total time: *00:48:42*

=== Part 2
I ended up using the same exact DFS as in Part 1, but with the base case replaced with a cache lookup. This time it was absolutely necessary.
```kt
fun findAllNumbers(buttons: List<Button>, num: Long) {
    if (!found.add(num)) return

    for (button in buttons) {
        findAllNumbers(buttons, button.press(num))
    }
}
```

The answer to both parts after running this function (there is an overloaded equivalent with a max depth for part 1) is `found.sum()`. Other than that, the main interesting part of my code is the `Button` class, which has a derived class for every type of button, each implementing a `pressInternal` method. This method is called by the implmementation of `Button.press()`, and checked with a global `cap` variable to handle the digit cap for part 2.

Total time: *00:05:00*
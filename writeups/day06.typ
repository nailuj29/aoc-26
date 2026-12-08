== Day 6: Obscured Airfield
Today was the first day I truly struggled. I ended up having to go to sleep, and get help online during part 2.

=== Part 1
Part 1 was (fairly) straightforward, and I managed to solve it without actually generating the grid, which was my main struggle in part 2.  After finding all lights on the edge (2 or 3 neighbors), I found all of their neighbors, removing them from the list of lights to search until there was only one light left. That light was the center.

Total time: *00:14:01*

=== Part 2
I struggled immensely to find the grid. The algorithm I ended up settling on was not my own unfortunately, so I won't talk about it too much. It essentially starts on an arbitrary corner, placing all lights it can unambiguously place (either haviong two neighbors or being an edge with a neighbor). I place these points in a `Map<Int, Pair<Int, Int>>`, since it will have a significantly lower cost (O($1$)) to find specific lights, and can still be updated in O($n$) time. After this grid is generated, it is a simple matter of applying flips and transposes using `.map` until the specified lights are where they are expected to be, as such:

```kt
coords.map {
    it.key to (gridSize - it.value.first - 1 to it.value.second)
}.toMap().toMutableMap()
```

Strangely, the operations I created (flip across x-axis, y-axis, and transpose) did not work on the test case, but did on my actual input.

As a side note, when playing around in the debugger to make sure all my offsets (calculated for lights, `1`, `2`, and `3`) converged to the same value, I found this fun Easter Egg in my data, which others online seemed to share: #image("assets/image.png")


// Part 2 sleepy time: 9:06:30
Total time: *02:23:00*, adjusted for 9:06:30 spent away from computer sleeping
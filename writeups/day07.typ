== Day 7: Lava Flows
This was yet another problem where I could not solve it immediately, due to an early-morning shift. I began work on the problem at 8:30AM.
// Wakeup time: 8:30A

=== Part 1
This part was easy, if not for a edge case that cost me almost half an hour. I programmed a fairly simple BFS and had it work on my test input, but not on my real input. After banging my head against that for a while, I transitioned to a DFS and got the same exact result. Odd. I looked through my input for a while, only to find that some locations are specified more than once. After refactoring my parsing code to allow locations to have multiple "dependencies", my DFS code worked just fine.

Total time: *00:54:58*

=== Part 2
"Oh, this looks easy, just replace `"SHOVEL"` in my DFS function call with `"X"`". It returned `null`. This is clearly some form of algebra problem, which I still have not gotten around to teaching myself how to solve. Considering that, and the fact that it is finals week, and I have some (much more important that AoC) school work to do, I unfortunately could not do this problem.
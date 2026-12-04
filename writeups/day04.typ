== Day 4: Perilous Pier
Today looked at first glance to be a "simple" string processing problem, leading to me spending more time than I should have trying to chuck a regex at it. It did not work.

=== Part 1
At first, this seemed like a problem a regex could solve. I looped through each prefix of each barcode, replacing all the "?"s with "."s, and passing it to the following helper function to generate and match a regex. 
```kt
fun testPattern(barcode: String, pattern: String): Boolean {
    val subPatterns = mutableListOf<String>()
    for (i in 1..<pattern.length) {
        subPatterns.add(pattern.substring(0, i))
    }
    val regex = Regex("^(${pattern})*(${subPatterns.joinToString("|")})?$")
    return regex.matches(barcode)
}
```
In theory, for the first example input, it would generate and match a regex like `^(rgb)*(r|rg)?$`. Unfortunately, this method does not work for any more complex strings, and would frequently only find a match when the entire string is matched. This, obviously, is not ideal. My eventual solution is fairly mathematical, and my helper function is almost 60 lines, so I'll just explain the logic here instead of wasting space with a long (and fairly repetitive) block of code.

The only parts we care about in solving this problem are positions of the colors. The "?"s can be completely ignored if we just use the indices. Take the example string `o??v???y`. The first color must be orange, the fourth green, and the eighth yellow. The smallest possible number that each of these indices has a different modulo against is the length of the smallest pattern that matches this string. My code used sets to easily detect any duplicate indices, and I needed 2 sets for each color (1 for the indices within the string, 1 in the search loop), hence the length of my code. If you are curious to see the code anyway, it is at the very top of Day04.kt in this repository.

Total time: *00:25:36*

=== Part 2
I used the same exact code. It just worked. After solving it, I refactored it into one helper function for both parts.

Total time: *00:03:24*
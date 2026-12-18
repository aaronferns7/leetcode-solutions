# leetcode-solutions

My solutions to LeetCode problems, written in Java and C.

Each file starts with a short header: the problem number and name, its difficulty, a link to the problem, and the time and space complexity of the solution.

## Solutions

| # | Problem | Difficulty | Language | Time | Space | Solution |
|---|---------|------------|----------|------|-------|----------|
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number/) | Easy | C | O(log n) | O(1) | [Palindrome Number.c](./Palindrome%20Number.c) |
| 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Java | O(n) | O(1) | [Missing Number.java](./Missing%20Number.java) |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Java | O(n) | O(1) | [Move Zeroes.java](./Move%20Zeroes.java) |
| 485 | [Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) | Easy | Java | O(n) | O(1) | [Max Consecutive Ones.java](./Max%20Consecutive%20Ones.java) |
| 1929 | [Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/) | Easy | Java | O(n) | O(n) | [Concatenation of Array.java](./Concatenation%20of%20Array.java) |

## Progress

| Difficulty | Solved |
|------------|--------|
| Easy | 5 |
| Medium | 0 |
| Hard | 0 |
| **Total** | **5** |

## Solution notes

### 268. Missing Number

**Problem:** `nums` contains `n` distinct numbers taken from the range `0..n`. One number in that range is missing — find it.

**Idea (Gauss sum):** If nothing were missing, the numbers `0, 1, 2, …, n` would add up to `n * (n + 1) / 2`. The array has every one of those except one, so its sum falls short of that total by exactly the missing number.

**Steps:**
1. `n = nums.length` — the range is `0..n`, which has `n + 1` numbers, but the array only holds `n`.
2. `expected = n * (n + 1) / 2` — the sum the range *should* have.
3. Loop through `nums` and add everything up into `sum`.
4. Return `expected - sum` — the gap is the missing number.

**Example:** `nums = [3, 0, 1]` → `n = 3`, `expected = 3 * 4 / 2 = 6`, `sum = 4`, answer `6 - 4 = 2`.

**Complexity:** one pass over the array, so **O(n) time**, and only a few integer variables, so **O(1) extra space**. No sorting or extra set needed.

**Note:** with LeetCode's constraint (`n ≤ 10^4`), `n * (n + 1) / 2` is about 5×10^7, well within `int`. For much larger `n`, an XOR approach (`ans ^= i ^ nums[i]` for every index, then `^= n`) avoids overflow entirely.

# leetcode-solutions

My solutions to LeetCode problems, written in Java and C.

Each file starts with a short header: the problem number and name, its difficulty, a link to the problem, and the time and space complexity of the solution.

## Solutions

| # | Problem | Difficulty | Language | Time | Space | Solution |
|---|---------|------------|----------|------|-------|----------|
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number/) | Easy | C | O(log n) | O(1) | [Palindrome Number.c](./Palindrome%20Number.c) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Java | O(n) | O(n) | [Contains Duplicate.java](./Contains%20Duplicate.java) |
| 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Java | O(n) | O(1) | [Missing Number.java](./Missing%20Number.java) |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Java | O(n) | O(1) | [Move Zeroes.java](./Move%20Zeroes.java) |
| 485 | [Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) | Easy | Java | O(n) | O(1) | [Max Consecutive Ones.java](./Max%20Consecutive%20Ones.java) |
| 1929 | [Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/) | Easy | Java | O(n) | O(n) | [Concatenation of Array.java](./Concatenation%20of%20Array.java) |

## Progress

| Difficulty | Solved |
|------------|--------|
| Easy | 6 |
| Medium | 0 |
| Hard | 0 |
| **Total** | **6** |

## Solution notes

### 217. Contains Duplicate

**Problem:** Given an integer array `nums`, return `true` if any value appears at least twice, and `false` if every element is distinct.

**Idea (HashSet as a "seen" list):** A `HashSet` stores unique values and can answer "is this value in here?" in O(1) average time. So walk the array once and remember every number you have already passed. The moment you meet a number that is already remembered, you have found a duplicate.

**Steps:**
1. Create an empty `HashSet<Integer> seen`.
2. Loop through `nums` from left to right.
3. For each `nums[i]`, check `seen.contains(nums[i])`:
   - if **yes**, this value appeared earlier, so return `true` immediately (no need to look at the rest of the array);
   - if **no**, add it with `seen.add(nums[i])` and move on.
4. If the loop ends without returning, no value repeated, so return `false`.

**Example 1:** `nums = [1, 2, 3, 1]`

| i | nums[i] | in `seen`? | action | `seen` after |
|---|---------|------------|--------|--------------|
| 0 | 1 | no | add | {1} |
| 1 | 2 | no | add | {1, 2} |
| 2 | 3 | no | add | {1, 2, 3} |
| 3 | 1 | **yes** | return `true` | — |

**Example 2:** `nums = [1, 2, 3, 4]` → every check misses, all four values get added, the loop ends, and the answer is `false`.

**Example 3:** `nums = [1, 1, 1, 3, 3, 4, 3, 2, 4, 2]` → the second element is already `1`, so it returns `true` at `i = 1` after looking at only two numbers.

**Complexity:** each element is checked and added at most once, and both HashSet operations are O(1) on average, so **O(n) time**. In the worst case (no duplicates) every element ends up in the set, so **O(n) extra space**.

**Why not other approaches?**
- **Brute force** (compare every pair with two nested loops): O(1) space but **O(n²)** time, which is too slow for `n` up to 10^5.
- **Sort first**, then check neighbours (`nums[i] == nums[i - 1]`): **O(n log n)** time and O(1) extra space (ignoring the sort's own stack), but it changes the input array. The HashSet trades memory for the faster O(n) time.

**Small shortcut:** `seen.add(x)` already returns `false` when `x` is in the set, so the check and the insert can be one line: `if (!seen.add(nums[i])) return true;`.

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

# 🧠 DSA in Java

My problem-solving notebook. For every problem I note the brute force I started with, the better approach, and the time and space complexity.

---

## 📂 Structure

```
dsa-java/
├── README.md
├── arrays/
│   ├── RotateArray.java
│   ├── MajorityElement.java
│   ├── SortColors.java
│   └── ArrayWithAllPalindromes.java
├── strings/
├── recursion/
└── ...
```

Each file starts with a comment holding the problem link, the approach, and the complexity.

---

## ✅ Solved Problems

| # | Problem | Platform | Level | Approach | Time | Space |
|---|---|---|---|---|---|---|
| 1 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | LeetCode 189 | Medium | Three reversals | O(n) | O(1) |
| 2 | [Majority Element](https://leetcode.com/problems/majority-element/) | LeetCode 169 | Easy | Boyer-Moore voting | O(n) | O(1) |
| 3 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | LeetCode 75 | Medium | Dutch National Flag | O(n) | O(1) |
| 4 | Array with All Palindromes | GeeksforGeeks | Basic | Reverse digits, return early | O(n·d) | O(1) |

*(d = number of digits in a number)*

---

## 🧩 Patterns I've Learned

- **Reversal trick:** rotate an array by reversing it in three steps
- **Voting:** cancel out different elements to find the majority
- **Three pointers:** `low`, `mid`, `high` to sort 0s, 1s and 2s in one pass
- **Early exit:** return as soon as the answer is known

---

## 🏃 How to Run

```bash
javac arrays/RotateArray.java
java arrays.RotateArray
```

---

## 📈 Progress

Solving regularly and adding a problem to the table after each one. ⭐ Star the repo to follow along!

# 🧠 DSA in Java

My problem-solving notebook. For every problem I note the brute force I started with, the better approach, and the time and space complexity.

---

## 📂 Structure

```
dsa-java/
├── README.md
├── arrays/
│   ├── WiggleSortII.java
│   ├── file.java
│   ├── file.java
│   └── file.java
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





# 🧠 DSA in Java

A structured collection of Data Structures and Algorithms problems solved using Java.

This repository documents my problem-solving journey, covering different DSA topics, approaches, optimization techniques, and time and space complexities.

My goal is to improve problem-solving skills, strengthen algorithmic thinking, and maintain a consistent coding practice.

---

## 📂 Repository Structure

```text
dsa-java/
│
├── README.md
│
├── arrays/
├── strings/
├── sorting/
├── searching/
├── hashing/
├── linked-list/
├── stack/
├── queue/
├── binary-search/
├── recursion/
├── backtracking/
├── trees/
├── graphs/
├── dynamic-programming/
└── ...
```

Each folder contains Java solutions related to its respective DSA topic.

Each solution includes:
- Problem name and platform link
- Approach or algorithm used
- Time and space complexity
- Important observations (where applicable)

---

## 📊 Solved Problems Tracker

| # | Problem | Platform | Difficulty | Approach | Time | Space |
|---|---|---|---|---|---|---|
| 1 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | LeetCode | Medium | Three Reversals | O(n) | O(1) |
| 2 | [Majority Element](https://leetcode.com/problems/majority-element/) | LeetCode | Easy | Boyer-Moore Voting | O(n) | O(1) |
| 3 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | LeetCode | Medium | Dutch National Flag | O(n) | O(1) |
| 4 | Array with All Palindromes | GeeksforGeeks | Basic | Digit Reversal | O(n·d) | O(1) |

*Update this table whenever a new problem is added.*

---

## 📚 Topics Covered

- [x] Arrays
- [ ] Strings
- [ ] Sorting and Searching
- [ ] Hashing
- [ ] Linked Lists
- [ ] Stacks and Queues
- [ ] Recursion and Backtracking
- [ ] Binary Search
- [ ] Trees and Binary Search Trees
- [ ] Graphs
- [ ] Greedy Algorithms
- [ ] Dynamic Programming

*Update the checklist as you start covering new topics.*

---

## 🧩 Problem-Solving Approaches

Some important techniques and patterns I practice:

- **Two Pointers:** Efficiently process arrays and strings.
- **Sliding Window:** Solve subarray and substring problems.
- **Binary Search:** Reduce search space efficiently.
- **Hashing:** Optimize lookups and frequency counting.
- **Backtracking:** Explore possible solutions through recursion.
- **Greedy:** Make locally optimal choices.
- **Dynamic Programming:** Solve overlapping subproblems efficiently.
- **Three Pointers:** Partition arrays in a single traversal.

---

## ⚙️ How to Run

Compile and run any Java solution using:

```bash
javac path/to/FileName.java
java -cp path/to FileName
```

Make sure Java JDK is installed on your system.

---

## 📈 Progress

I regularly practice Data Structures and Algorithms and update this repository with new solutions.

Every problem is an opportunity to learn a new pattern, improve an existing approach, and write more efficient code.

⭐ If you find this repository useful, consider giving it a star!

---

**Language:** Java  
**Platforms:** LeetCode | GeeksforGeeks  
**Focus:** Data Structures | Algorithms | Problem Solving

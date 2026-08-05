# Assignment 3 — Scholarship Distribution (Greedy)

A college has a limited budget `B` for scholarships. Each of `N` students has a minimum scholarship amount they will accept. Each student gets at most one scholarship. Award as many students as possible without exceeding the budget.

## Build & run

```bash
javac ScholarshipDistribution.java
java ScholarshipDistribution < tests/sample1_input.txt
```

Windows PowerShell:

```powershell
Get-Content tests\sample1_input.txt | java ScholarshipDistribution
```

## Approach

Sort requirements ascending and greedily award the cheapest students first; stop when the next student would exceed the budget. Sorting is optimal because any set of `k` students can be awarded iff the sum of the `k` cheapest requirements fits the budget.

**Complexity:** `O(N log N)` time, `O(N)` space.

## Input

```
N B
s_1 s_2 ... s_N
```

## Samples

| Sample | N | B | Sorted requirements | Computed | Expected |
|---|---|---|---|---|---|
| 1 | 5 | 20 | `2,4,5,6,8` | 4 | 4 ✅ |
| 2 | 4 | 10 | `2,3,5,7` | 3 | 3 ✅ |

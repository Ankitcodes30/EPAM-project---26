# Assignment 3 — Greedy & Dynamic Programming

Two problems in Java, each with its own source file and sample test cases.

```
Assignment - 3/
├── ScholarshipDistribution.java   (greedy)
├── MaximumLearningPoints.java     (DP)
└── tests/
    ├── scholarship-distribution/
    │   ├── sample1_input.txt
    │   ├── sample1_expected.txt
    │   ├── sample2_input.txt
    │   └── sample2_expected.txt
    └── max-learning-points/
        ├── sample1_input.txt
        ├── sample1_expected.txt
        ├── sample2_input.txt
        └── sample2_expected.txt
```

## Build & run

```bash
javac <ClassName>.java
java <ClassName> < tests\<problem-folder>\sample1_input.txt
```

Windows PowerShell:

```powershell
Get-Content tests\scholarship-distribution\sample1_input.txt | java ScholarshipDistribution
```

## 1. Scholarship Distribution (Greedy)

`N` students each demand a minimum scholarship amount; budget is `B`. Each student gets at most one scholarship. Award as many students as possible within budget.

**Approach:** sort requirements ascending and take the cheapest first, stopping when the budget would be exceeded. `O(N log N)` time, `O(N)` space.

**Input:** `N B`, then `N` scholarship amounts.

**Samples:**

| Sample | N | B | Sorted | Computed | Expected |
|---|---|---|---|---|---|
| 1 | 5 | 20 | `2,4,5,6,8` | 4 | 4 ✅ |
| 2 | 4 | 10 | `2,3,5,7` | 3 | 3 ✅ |

## 2. Maximum Learning Points (DP)

`N` topics in order, each worth some learning points. The student solves one topic per day but cannot pick two consecutive topics (fatigue). Maximize total points.

**Approach:** classic "house robber" DP — `dp[i] = max(dp[i-1], dp[i-2] + points[i])`, kept as two rolling variables. `O(N)` time, `O(1)` space.

**Input:** `N`, then `N` point values.

**Samples:**

| Sample | N | Points | Computed | Expected |
|---|---|---|---|---|
| 1 | 6 | `5,1,2,10,6,2` | 17 | 17 ✅ |
| 2 | 5 | `3,2,7,10,12` | 22 | 22 ✅ |

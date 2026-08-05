# Efficiently Reachable Cities

A country's highway system is modeled as an undirected graph of `N`
cities and `M` roads. A city is **efficiently reachable** from the
capital (city `1`) if the shortest path to it (in number of roads) is
`<= D`. Cities that aren't reachable at all don't count. Find the total
number of efficiently reachable cities, including the capital.

## Approach

1. Build an adjacency list from the `M` edges (undirected).
2. BFS from city `1`. Because every road has the same "weight" (1 hop),
   BFS discovers nodes in strictly increasing order of shortest
   distance — so the first time a node is reached, that's its shortest
   distance from the capital.
3. `dist[1] = 0` (always `<= D`, since `D >= 0` per the constraints).
   For every newly discovered node `v` from `u`: `dist[v] = dist[u] + 1`,
   and count it if `dist[v] <= D`.
4. Nodes that are never reached (disconnected from the capital) simply
   never get counted — no special-casing needed.

BFS (iterative, queue-based) is used instead of recursive DFS to avoid
stack overflow on large or skewed graphs.

**Complexity:** `O(N + M)` time, `O(N + M)` space — comfortably fits
`N ≤ 10^5`, `M ≤ 2×10^5`.

## Build & run

```bash
javac Main.java
java Main < tests/sample1_input.txt
```

### Input format
```
N M D
u_1 v_1
...
u_M v_M
```

### Output format
A single integer: the number of efficiently reachable cities.

## Verification

Both samples from the problem statement were checked against an
independent Python implementation of the same BFS logic before writing
the Java version, and both matched exactly:

| Sample | N | M | D | Distances (node 1..N) | Computed | Expected |
|---|---|---|---|---|---|---|
| 1 | 7 | 8 | 2 | `0,1,1,2,2,2,3` | 6 | 6 ✅ |
| 2 | 6 | 5 | 1 | `0,1,2,1,2,3`   | 3 | 3 ✅ |

## Project structure

```
efficiently-reachable-cities/
├── Main.java
├── README.md
├── .gitignore
└── tests/
    ├── sample1_input.txt
    ├── sample1_expected.txt
    ├── sample2_input.txt
    └── sample2_expected.txt
```

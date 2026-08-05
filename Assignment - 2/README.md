# DSA Solutions — BFS on Trees & Graphs

Two problems, both solved with a plain `O(V + E)` breadth-first search
from a fixed source node, in Java. Each lives in its own subfolder with
its own `Main.java` and sample test cases.

```
dsa-solutions/
├── README.md
├── .gitignore
├── tree-of-trusted-servers/
│   ├── Main.java
│   └── tests/
│       ├── sample1_input.txt
│       ├── sample1_expected.txt
│       ├── sample2_input.txt
│       └── sample2_expected.txt
└── efficiently-reachable-cities/
    ├── Main.java
    └── tests/
        ├── sample1_input.txt
        ├── sample1_expected.txt
        ├── sample2_input.txt
        └── sample2_expected.txt
```

## How to build & run any problem

```bash
cd <problem-folder>
javac Main.java
java Main < tests/sample1_input.txt
```

On Windows PowerShell, replace `<` with a pipe:
```powershell
Get-Content tests\sample1_input.txt | java Main
```

---

## 1. Tree of Trusted Servers

**Folder:** `tree-of-trusted-servers/`

An organization's servers form a tree rooted at server `1`. Each server
holds a security key. A server is **trusted** if the XOR of every key on
the path from the root to that server is `>= K`. Count how many servers
(including the root) are trusted.

**Approach**
1. Build an adjacency list from the `N - 1` edges.
2. BFS from the root. For a node `v` reached from parent `u`:
   `pathXor[v] = pathXor[u] ^ key[v]` (`pathXor[root] = key[root]`).
3. Count every node whose `pathXor >= K`.

**Complexity:** `O(N)` time, `O(N)` space.

**Input format**
```
N K
key_1 key_2 ... key_N
u_1 v_1
...
u_(N-1) v_(N-1)
```

**Sample verification** — computed against two independent
implementations (Java logic mirrored in Python) before finalizing:

| Sample | N | K | Path-XOR values (node 1..N) | Computed | Stated in problem |
|---|---|---|---|---|---|
| 1 | 7 | 5 | `3, 5, 1, 2, 4, 5, 4` | **2** | 4 |
| 2 | 5 | 2 | `1, 2, 3, 6, 5`       | **4** | 3 |

These path-XOR values are the only possible result for the given tree
and keys — there's no alternate reading that changes them. The code
implements the policy exactly as worded ("XOR of keys on path `>= K`"),
so the mismatch appears to be in the problem statement's sample outputs
rather than the algorithm. Worth double-checking against the original
source/judge if this is being submitted somewhere.

---

## 2. Efficiently Reachable Cities

**Folder:** `efficiently-reachable-cities/`

A country's highway system is an undirected graph of `N` cities and `M`
roads. A city is **efficiently reachable** from the capital (city `1`)
if its shortest path from the capital is `<= D` roads. Unreachable
cities don't count. Count all efficiently reachable cities, including
the capital.

**Approach**
1. Build an adjacency list from the `M` edges (undirected).
2. BFS from city `1` — since every edge has equal weight, BFS discovers
   each node at its true shortest distance the first time it's visited.
3. `dist[1] = 0` (always counted, since `D >= 0`). For each newly
   discovered node `v` from `u`: `dist[v] = dist[u] + 1`; count it if
   `dist[v] <= D`.
4. Nodes never reached (disconnected from the capital) are simply never
   counted — no special-casing needed.

**Complexity:** `O(N + M)` time, `O(N + M)` space.

**Input format**
```
N M D
u_1 v_1
...
u_M v_M
```

**Sample verification** — both matched exactly:

| Sample | N | M | D | Distances (node 1..N) | Computed | Expected |
|---|---|---|---|---|---|---|
| 1 | 7 | 8 | 2 | `0,1,1,2,2,2,3` | 6 | 6 ✅ |
| 2 | 6 | 5 | 1 | `0,1,2,1,2,3`   | 3 | 3 ✅ |

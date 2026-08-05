# Tree of Trusted Servers

A tree of `N` servers is rooted at server `1`. Each server holds a
security key. A server is **trusted** if the XOR of every key on the
path from the root to that server is `>= K`. The task is to count how
many servers (including the root) are trusted.

## Approach

1. Build an adjacency list from the `N - 1` edges.
2. BFS from the root. For a node `v` reached from parent `u`:
   `pathXor[v] = pathXor[u] ^ key[v]`
   (`pathXor[root] = key[root]`, since the path from the root to itself
   is just the root.)
3. While visiting each node, check `pathXor[node] >= K` and tally it.

BFS (iterative, queue-based) is used instead of recursive DFS so a skewed
tree (e.g. a straight chain of `1e5` nodes) can't overflow the call stack.

**Complexity:** `O(N)` time, `O(N)` space — easily fits `N ≤ 10^5`.

## Build & run

```bash
javac Main.java
java Main < tests/sample1_input.txt
```

### Input format
```
N K
key_1 key_2 ... key_N
u_1 v_1
...
u_(N-1) v_(N-1)
```

### Output format
A single integer: the number of trusted servers.

## A note on the sample outputs

While verifying this solution against the two samples given in the
problem statement, the computed results didn't match the stated expected
outputs:

| Sample | N | K | Computed path-XOR values (node 1..N) | Trusted (`>= K`) | Stated expected |
|---|---|---|---|---|---|
| 1 | 7 | 5 | `3, 5, 1, 2, 4, 5, 4` | **2** | 4 |
| 2 | 5 | 2 | `1, 2, 3, 6, 5`       | **4** | 3 |

The path-XOR values above are the direct, unambiguous result of XOR-ing
keys along each root-to-node path for the given tree — there's no
alternate reading of the edges/keys that changes them. So the code here
implements the policy exactly as stated in the problem text ("XOR of all
keys on the path from root to node is `>= K`"). If you're submitting this
to a specific judge/portal and it disagrees, it's worth double-checking
that judge's own sample — the samples quoted in the prompt may simply
be mistaken.

## Project structure

```
tree-of-trusted-servers/
├── Main.java
├── README.md
├── .gitignore
└── tests/
    ├── sample1_input.txt
    ├── sample1_expected.txt
    ├── sample2_input.txt
    └── sample2_expected.txt
```

# Assignment 2 — BFS on Trees & Graphs

Two Java problems solved with `O(V + E)` BFS from a fixed source node.

```
Assignment - 2/
├── TreeTrustedServers.java
├── EfficientlyReachableCities.java
└── tests/
    ├── sample1_input.txt
    ├── sample1_expected.txt
    ├── sample2_input.txt
    └── sample2_expected.txt
```

## Build & run

```bash
javac TreeTrustedServers.java
java TreeTrustedServers < tests/sample1_input.txt
```

Windows PowerShell (no `<` redirection):

```powershell
Get-Content tests\sample1_input.txt | java TreeTrustedServers
```

## 1. Tree of Trusted Servers

Servers form a tree rooted at server `1`, each holding a security key. A server is **trusted** if the XOR of all keys on the root-to-server path is `>= K`. Count trusted servers (root included).

**Approach:** BFS from root, tracking `pathXor[v] = pathXor[u] ^ key[v]`; count nodes where `pathXor >= K`. `O(N)` time, `O(N)` space.

**Input:** `N K`, then `N` keys, then `N-1` edges.

**Note:** The code matches the problem statement's policy ("path XOR `>= K`"). Sample outputs stated in the problem (`2` and `4`) don't match the computed path-XOR values — the mismatch appears to be in the problem's sample outputs, not the algorithm.

## 2. Efficiently Reachable Cities

An undirected graph of `N` cities and `M` roads. A city is **efficiently reachable** from the capital (city `1`) if its shortest path is `<= D` roads. Count them (capital included).

**Approach:** BFS from city `1`; count nodes with `dist <= D`. Unreachable nodes are never counted. `O(N + M)` time, `O(N + M)` space.

**Input:** `N M D`, then `M` edges.

Both samples verified against expected outputs.

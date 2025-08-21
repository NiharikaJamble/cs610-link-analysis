# HITS and PageRank Algorithms - CS610 Project (NJIT Fall 2023)

This project implements two foundational link analysis algorithms used in network graph analysis:

- **HITS (Hyperlink-Induced Topic Search)** - Identifies *hubs* and *authorities* in a network.
- **PageRank** - Google's original algorithm to rank nodes (e.g., web pages) based on incoming links.

Developed as part of CS610 – Data Structures and Algorithms at the **New Jersey Institute of Technology**.

---

## Algorithms Overview

### PageRank
PageRank assigns a rank to each node based on how many other nodes point to it and how important those linking nodes are. It's an iterative algorithm based on a damping factor (fixed at 0.85 here).

### HITS
HITS calculates two scores for each node:
- **Authority**: How valuable the content is.
- **Hub**: How good the node is at linking to useful content.

Both are computed through synchronous updates over several iterations.

---

## File Descriptions

| File | Description |
|------|-------------|
| `pgrk6550.java` | Java implementation of PageRank |
| `hits6550.java` | Java implementation of HITS |
| `samplegraph.txt` | Test graph with 4 nodes |
| `verylargegraph.txt` | Larger input graph |
| `PRP_6550.txt` | Project writeup, usage instructions, and known bugs |

---

## How to Run

Ensure Java is installed.

### Compile:
```bash
javac pgrk6550.java
javac hits6550.java

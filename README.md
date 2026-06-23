# Java Algorithms Library

A comprehensive Java library of common algorithms and data structures, ready to use as a dependency or reference.

## Contents

| Package | What's inside |
|---|---|
| `sorting` | Bubble, Selection, Insertion, Merge, Quick, Heap Sort |
| `searching` | Linear, Binary (iterative & recursive), Jump, Interpolation Search |
| `datastructures` | Singly Linked List, Binary Search Tree |
| `graph` | BFS, DFS, Topological Sort (Kahn), Dijkstra's Shortest Path |
| `dynamic` | Fibonacci, 0/1 Knapsack, LCS, LIS, Coin Change, Edit Distance, Max Subarray |

## Requirements

- Java 17+
- Maven 3.8+

## Build

```bash
mvn clean package
```

## Run Tests

```bash
mvn test
```

## Usage Example

```java
import com.algorithms.sorting.SortingAlgorithms;
import com.algorithms.dynamic.DynamicProgramming;

int[] arr = {5, 3, 8, 1, 9};
SortingAlgorithms.mergeSort(arr, 0, arr.length - 1);
// arr is now [1, 3, 5, 8, 9]

long fib = DynamicProgramming.fibonacci(10); // 55
```

## Upload to GitHub

```bash
git init
git add .
git commit -m "Initial commit: Java algorithms library"
git remote add origin https://github.com/YOUR_USERNAME/java-algorithms-lib.git
git push -u origin main
```

## License

MIT

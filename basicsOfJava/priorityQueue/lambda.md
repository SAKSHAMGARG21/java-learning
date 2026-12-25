### Java PriorityQueue with Lambda

**1. Ascending Order (Min Heap)**

```java
PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> a - b);
```

**2. Descending Order (Max Heap)**

```java
PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
```

**3. Sort int[] by first element**

```java
PriorityQueue<int[]> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(a[0], b[0])
);
```

**4. Sort int[] by second element in descending order**

```java
PriorityQueue<int[]> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(b[1], a[1])
);
```

**5. Sort by first element ascending, then second descending**

```java
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
    if (a[0] == b[0]) {
        return Integer.compare(b[1], a[1]);
    }
    return Integer.compare(a[0], b[0]);
});
```

**6. Custom object sorting**

```java
PriorityQueue<Pair> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(a.val, b.val)
);
```

**7. Using Comparator**

```java
// Min Heap
PriorityQueue<Integer> pq = new PriorityQueue<>();

// Max Heap
PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
```

**Tip:** Prefer `Integer.compare(a, b)` over `a - b` to prevent integer overflow. Use `poll()` repeatedly to retrieve elements in sorted order.
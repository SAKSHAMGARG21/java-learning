### 1. Sort Map by Key (Ascending)

```java
Map<Integer, Integer> map = new TreeMap<>(
    (a, b) -> Integer.compare(a, b)
);
```

### 2. Sort Map by Key (Descending)

```java
Map<Integer, Integer> map = new TreeMap<>(
    (a, b) -> Integer.compare(b, a)
);
```

### 3. PriorityQueue of Map Entries by Value (Ascending)

```java
PriorityQueue<Map.Entry<Integer, Integer>> pq =
    new PriorityQueue<>((a, b) ->
        Integer.compare(a.getValue(), b.getValue())
    );

pq.addAll(map.entrySet());
```

### 4. By Value (Descending)

```java
PriorityQueue<Map.Entry<Integer, Integer>> pq =
    new PriorityQueue<>((a, b) ->
        Integer.compare(b.getValue(), a.getValue())
    );

pq.addAll(map.entrySet());
```

### 5. By Value Descending, Key Ascending if Values Are Equal

```java
PriorityQueue<Map.Entry<Integer, Integer>> pq =
    new PriorityQueue<>((a, b) -> {
        if (a.getValue().equals(b.getValue())) {
            return Integer.compare(a.getKey(), b.getKey());
        }
        return Integer.compare(b.getValue(), a.getValue());
    });

pq.addAll(map.entrySet());
```

### 6. PriorityQueue of Keys Based on Map Frequency

```java
PriorityQueue<Integer> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(map.get(b), map.get(a))
);

pq.addAll(map.keySet());
```

### 7. Print in Sorted Order

```java
while (!pq.isEmpty()) {
    int key = pq.poll();
    System.out.println(key + " " + map.get(key));
}
```

**Approach 6 is particularly useful for frequency-based DSA questions like Top K Frequent Elements.**
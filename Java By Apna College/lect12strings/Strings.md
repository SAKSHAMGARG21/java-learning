# Strings in Java (Complete Guide)

A **String** in Java is a sequence of characters. It is one of the most commonly used classes in Java and belongs to the `java.lang` package.

```java
String name = "Saksham";
```

---

# 1. What is a String?

A String is an **object** that represents a sequence of characters.

```java
String s = "Hello";
```

Even though it looks like a primitive datatype, **String is actually a class.**

```java
System.out.println(s.getClass());
```

Output

```
class java.lang.String
```

---

# 2. Why String is Immutable?

Once a String object is created, **its value cannot be changed.**

Example

```java
String s = "Java";

s.concat(" Programming");

System.out.println(s);
```

Output

```
Java
```

Because `concat()` creates a new object.

Correct way

```java
s = s.concat(" Programming");

System.out.println(s);
```

Output

```
Java Programming
```

---

# 3. Why did Java make String Immutable?

### Security

Used in

* Database URL
* File paths
* Network connections

If mutable

```java
String url = "jdbc:mysql://localhost/db";
```

Someone could change it.

---

### Thread Safety

Multiple threads can safely use the same String object.

---

### Hashcode Caching

String hashcode is calculated once.

Example

```java
HashMap<String,Integer> map = new HashMap<>();
```

Fast lookups.

---

### String Pool

Allows reuse of String objects.

Saves memory.

---

# 4. Ways to Create String

## Method 1

Using Literal

```java
String s = "Hello";
```

Stored inside String Pool.

---

## Method 2

Using new keyword

```java
String s = new String("Hello");
```

Always creates a new object.

---

## Method 3

Character Array

```java
char arr[] = {'H','e','l','l','o'};

String s = new String(arr);
```

---

## Method 4

Byte Array

```java
byte arr[] = {65,66,67};

String s = new String(arr);

System.out.println(s);
```

Output

```
ABC
```

---

# 5. Memory Representation

```java
String s1 = "Java";
String s2 = "Java";
String s3 = new String("Java");
```

Memory

```
String Pool

+--------+
| Java   |<----- s1
+--------+
      ^
      |
     s2

Heap

+--------+
| Java   |<----- s3
+--------+
```

---

# 6. String Pool

String Pool is a special memory area inside Heap.

Example

```java
String a = "Hello";
String b = "Hello";
```

Only one object created.

```
Pool

+--------+
| Hello  |
+--------+
   ^   ^
   |   |
   a   b
```

---

# 7. intern()

Moves String into Pool.

```java
String s1 = new String("Java");

String s2 = s1.intern();

System.out.println(s1 == s2);
```

Output

```
false
```

Because

```
s1 -> Heap

s2 -> Pool
```

---

# 8. == vs equals()

## ==

Checks reference.

```java
String a = "Hello";
String b = "Hello";

System.out.println(a == b);
```

Output

```
true
```

---

```java
String a = new String("Hello");
String b = new String("Hello");

System.out.println(a == b);
```

Output

```
false
```

Different objects.

---

## equals()

Checks content.

```java
String a = new String("Hello");
String b = new String("Hello");

System.out.println(a.equals(b));
```

Output

```
true
```

---

# 9. compareTo()

Lexicographical comparison.

```java
System.out.println("Apple".compareTo("Banana"));
```

Output

```
negative
```

---

```java
System.out.println("Banana".compareTo("Apple"));
```

Output

```
positive
```

---

```java
System.out.println("Apple".compareTo("Apple"));
```

Output

```
0
```

---

# 10. compareToIgnoreCase()

```java
System.out.println("java".compareToIgnoreCase("JAVA"));
```

Output

```
0
```

---

# 11. Common String Methods

## length()

```java
String s = "Programming";

System.out.println(s.length());
```

Output

```
11
```

---

## charAt()

```java
String s = "Java";

System.out.println(s.charAt(2));
```

Output

```
v
```

---

## substring()

```java
String s = "Programming";

System.out.println(s.substring(3));
```

Output

```
gramming
```

---

```java
System.out.println(s.substring(3,7));
```

Output

```
gram
```

---

## contains()

```java
String s = "Java Programming";

System.out.println(s.contains("Program"));
```

Output

```
true
```

---

## startsWith()

```java
s.startsWith("Java");
```

---

## endsWith()

```java
s.endsWith("ing");
```

---

## indexOf()

```java
String s = "Programming";

System.out.println(s.indexOf('g'));
```

Output

```
3
```

---

## lastIndexOf()

```java
System.out.println(s.lastIndexOf('g'));
```

Output

```
10
```

---

## replace()

```java
String s = "apple";

System.out.println(s.replace('p','x'));
```

Output

```
axxle
```

---

## replaceAll()

Uses Regular Expression.

```java
String s = "abc123";

System.out.println(s.replaceAll("[0-9]",""));
```

Output

```
abc
```

---

## trim()

```java
String s = "   Java   ";

System.out.println(s.trim());
```

Output

```
Java
```

---

## strip()

Unicode aware.

```java
s.strip();
```

---

## toUpperCase()

```java
s.toUpperCase();
```

---

## toLowerCase()

```java
s.toLowerCase();
```

---

## isEmpty()

```java
"".isEmpty();
```

---

## isBlank()

```java
"   ".isBlank();
```

Returns true.

---

## split()

```java
String s = "A,B,C,D";

String arr[] = s.split(",");
```

---

## join()

```java
String s = String.join("-","Java","Python","C++");
```

Output

```
Java-Python-C++
```

---

## repeat()

```java
"Hi".repeat(3);
```

Output

```
HiHiHi
```

---

# 12. String Concatenation

### +

```java
String s = "Java" + " Programming";
```

---

### concat()

```java
String s = "Java";

s = s.concat(" Programming");
```

---

### StringBuilder

Best for loops.

```java
StringBuilder sb = new StringBuilder();

for(int i=0;i<1000;i++)
{
    sb.append(i);
}
```

---

# 13. StringBuilder vs StringBuffer vs String

| Feature     | String                         | StringBuilder                 | StringBuffer                 |
| ----------- | ------------------------------ | ----------------------------- | ---------------------------- |
| Mutable     | ❌                              | ✅                             | ✅                            |
| Thread Safe | Yes (immutable)                | ❌                             | ✅                            |
| Speed       | Slow for repeated modification | Fastest                       | Slower                       |
| Use Case    | Read-only text                 | Single-threaded modifications | Multi-threaded modifications |

---

# 14. StringBuilder

```java
StringBuilder sb = new StringBuilder("Java");

sb.append(" Programming");

System.out.println(sb);
```

Methods

```
append()

insert()

delete()

deleteCharAt()

replace()

reverse()

capacity()

ensureCapacity()

setCharAt()
```

---

# 15. StringBuffer

Same API as StringBuilder.

Difference

Methods are synchronized.

```java
StringBuffer sb = new StringBuffer();

sb.append("Hello");
```

---

# 16. String Formatting

```java
String name = "Saksham";
int age = 22;

String s = String.format("Name=%s Age=%d",name,age);
```

Output

```
Name=Saksham Age=22
```

---

# 17. Escape Characters

```java
\"   Double Quote

\'   Single Quote

\\   Backslash

\n   New Line

\t   Tab

\r   Carriage Return

\b   Backspace
```

Example

```java
System.out.println("Hello\nWorld");
```

---

# 18. String to Primitive Conversion

```java
int x = Integer.parseInt("100");

double d = Double.parseDouble("10.5");

boolean b = Boolean.parseBoolean("true");
```

---

# 19. Primitive to String

```java
String s1 = String.valueOf(100);

String s2 = Integer.toString(100);
```

---

# 20. String Tokenization

```java
String s = "Java Python C++";

StringTokenizer st = new StringTokenizer(s);

while(st.hasMoreTokens())
{
    System.out.println(st.nextToken());
}
```

---

# 21. String Interview Programs

### Reverse String

```java
String s = "Java";

String rev = "";

for(int i=s.length()-1;i>=0;i--)
{
    rev += s.charAt(i);
}

System.out.println(rev);
```

---

### Using StringBuilder

```java
String rev = new StringBuilder("Java").reverse().toString();
```

---

### Palindrome

```java
String s = "madam";

boolean isPalindrome = s.equals(new StringBuilder(s).reverse().toString());

System.out.println(isPalindrome);
```

---

### Count Vowels

```java
String s = "Programming";

int count = 0;

for(char ch : s.toLowerCase().toCharArray())
{
    if("aeiou".indexOf(ch) != -1)
        count++;
}

System.out.println(count);
```

---

### Count Frequency of Characters

```java
String s = "programming";

Map<Character,Integer> map = new HashMap<>();

for(char ch : s.toCharArray())
{
    map.put(ch, map.getOrDefault(ch,0)+1);
}

System.out.println(map);
```

---

### Remove Duplicate Characters

```java
String s = "programming";

StringBuilder result = new StringBuilder();
Set<Character> seen = new LinkedHashSet<>();

for(char c : s.toCharArray())
{
    if(seen.add(c))
        result.append(c);
}

System.out.println(result);
```

---

### Check Anagram

```java
String a = "listen";
String b = "silent";

char[] arr1 = a.toCharArray();
char[] arr2 = b.toCharArray();

Arrays.sort(arr1);
Arrays.sort(arr2);

System.out.println(Arrays.equals(arr1, arr2));
```

---

### Count Words

```java
String s = "Java is awesome";

String words[] = s.trim().split("\\s+");

System.out.println(words.length);
```

---

# 22. Time Complexity of Common Operations

| Operation                | Complexity                              |
| ------------------------ | --------------------------------------- |
| `length()`               | O(1)                                    |
| `charAt(i)`              | O(1)                                    |
| `equals()`               | O(n)                                    |
| `compareTo()`            | O(n)                                    |
| `substring()`            | O(n) (copies characters in modern Java) |
| `contains()`             | O(n × m) worst case                     |
| `indexOf()`              | O(n)                                    |
| `replace()`              | O(n)                                    |
| `split()`                | O(n) + regex cost                       |
| `toCharArray()`          | O(n)                                    |
| `concat()`               | O(n + m)                                |
| `StringBuilder.append()` | Amortized O(1) per append               |

---

# 23. Frequently Asked Interview Questions

1. Why is `String` immutable?
2. What is the String Constant Pool?
3. Difference between `==` and `equals()`?
4. Difference between `String`, `StringBuilder`, and `StringBuffer`?
5. What does `intern()` do?
6. Why is `String` `final`?
7. How does `hashCode()` work for `String`?
8. How is string concatenation optimized by the compiler?
9. Why is `StringBuilder` preferred in loops?
10. Explain memory allocation for string literals and `new String()`.
11. What is the difference between `isEmpty()` and `isBlank()`?
12. Explain `replace()` vs `replaceAll()`.
13. How do you reverse a string without using library methods?
14. How do you find the first non-repeated character in a string?
15. How do you check if two strings are rotations of each other?

# Java Strings Interview Questions with Detailed Answers

---

# 1. Why is String immutable?

A **String is immutable**, meaning once a String object is created, its content cannot be changed.

```java
String s = "Java";
s.concat(" Programming");

System.out.println(s);
```

Output

```text
Java
```

The `concat()` method creates a new String object instead of modifying the existing one.

```java
s = s.concat(" Programming");
System.out.println(s);
```

Output

```text
Java Programming
```

### Why Java made String immutable

### a) Security

Strings are used in:

* Database URLs
* File paths
* Network connections
* Class loading

Example

```java
String path = "/etc/config";
```

If Strings were mutable, malicious code could change the path after security checks.

---

### b) Thread Safety

Immutable objects are naturally thread-safe.

```java
String message = "Hello";
```

Multiple threads can read it simultaneously without synchronization.

---

### c) String Pool

Immutable Strings allow multiple references to share the same object.

```java
String a = "Java";
String b = "Java";
```

Both point to the same object.

---

### d) HashMap Optimization

Hash code is cached because the String never changes.

```java
HashMap<String,Integer> map = new HashMap<>();
```

Searching becomes faster.

---

### e) Performance

No need to create defensive copies.

---

# 2. What is String Constant Pool?

String Constant Pool (SCP) is a special area in the heap where Java stores unique String literals.

Example

```java
String a = "Java";
String b = "Java";
String c = "Java";
```

Only one object exists.

```
Pool

+------+
| Java |
+------+
 ^  ^  ^
 |  |  |
 a  b  c
```

---

When using `new`

```java
String s = new String("Java");
```

Memory

```
Pool

+------+
| Java |
+------+

Heap

+------+
| Java |
+------+
```

Two objects exist.

---

Advantages

* Saves memory
* Faster comparison
* Reduces Garbage Collection

---

# 3. Difference between `==` and `equals()`

## ==

Compares references.

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
```

Output

```
false
```

Different objects.

---

```java
String a = "Java";
String b = "Java";

System.out.println(a == b);
```

Output

```
true
```

Same pool object.

---

## equals()

Compares contents.

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a.equals(b));
```

Output

```
true
```

---

Summary

| ==                             | equals()                       |
| ------------------------------ | ------------------------------ |
| Reference comparison           | Content comparison             |
| Faster                         | Slightly slower                |
| Can return false for same text | Returns true if contents match |

---

# 4. Difference between String, StringBuilder and StringBuffer

| Feature     | String               | StringBuilder | StringBuffer |
| ----------- | -------------------- | ------------- | ------------ |
| Mutable     | No                   | Yes           | Yes          |
| Thread Safe | Immutable            | No            | Yes          |
| Performance | Slow                 | Fastest       | Slower       |
| Memory      | Creates many objects | One object    | One object   |

---

Example

Using String

```java
String s = "";

for(int i=0;i<5;i++)
{
    s += i;
}
```

Creates many objects.

---

Using StringBuilder

```java
StringBuilder sb = new StringBuilder();

for(int i=0;i<5;i++)
{
    sb.append(i);
}
```

Only one object.

---

Use Cases

String

```
Read-only text
```

StringBuilder

```
Loop
Dynamic String
Single Thread
```

StringBuffer

```
Multi-threaded application
```

---

# 5. What does `intern()` do?

Moves or returns the String from the String Pool.

```java
String s1 = new String("Java");

String s2 = s1.intern();

System.out.println(s1 == s2);
```

Output

```
false
```

Memory

```
Heap

Java  <-- s1

Pool

Java <-- s2
```

---

Example

```java
String s1 = new String("Java");
String s2 = "Java";

System.out.println(s1 == s2);

s1 = s1.intern();

System.out.println(s1 == s2);
```

Output

```
false
true
```

---

# 6. Why is String final?

Declaration

```java
public final class String
```

Reasons

### Security

Nobody can modify String behavior.

---

### Immutability

No subclass can override methods.

---

### Performance

Compiler can optimize String operations.

---

### Reliability

Prevents changing methods like

```java
hashCode()

equals()

length()
```

---

# 7. How does `hashCode()` work for String?

Formula

```
s[0]*31^(n−1)
+
s[1]*31^(n−2)
+
...
```

Implementation

```java
int h = 0;

for(char c : value)
{
    h = 31 * h + c;
}
```

Example

```
ABC

A = 65
B = 66
C = 67

hash

= 65×31² + 66×31 + 67

= 64578
```

(Java caches the computed hash code after the first calculation.)

---

# 8. How does Java optimize string concatenation?

Example

```java
String s = "Hello" + "World";
```

Compiler converts it into

```java
String s = "HelloWorld";
```

Compile-time optimization.

---

Runtime example

```java
String a = "Hello";

String b = a + "World";
```

Compiler generates

```java
StringBuilder sb = new StringBuilder();

sb.append(a);

sb.append("World");

String b = sb.toString();
```

---

Inside loop

```java
String s = "";

for(int i=0;i<1000;i++)
{
    s += i;
}
```

Creates thousands of objects.

Better

```java
StringBuilder sb = new StringBuilder();

for(int i=0;i<1000;i++)
{
    sb.append(i);
}
```

---

# 9. Why is StringBuilder preferred in loops?

Bad

```java
String s = "";

for(int i=0;i<1000;i++)
{
    s += i;
}
```

Creates

```
1000+

String objects
```

Time

```
O(n²)
```

---

Good

```java
StringBuilder sb = new StringBuilder();

for(int i=0;i<1000;i++)
{
    sb.append(i);
}
```

Time

```
O(n)
```

---

# 10. Explain memory allocation of String literal vs `new String()`

### Literal

```java
String a = "Java";
```

Memory

```
Pool

Java
 ^
 |
 a
```

---

Another literal

```java
String b = "Java";
```

```
Pool

Java
 ^   ^
 |   |
 a   b
```

One object.

---

Using new

```java
String c = new String("Java");
```

```
Pool

Java

Heap

Java
 ^
 |
 c
```

Two objects.

---

# 11. Difference between `isEmpty()` and `isBlank()`

### isEmpty()

Checks length.

```java
"".isEmpty()
```

Output

```
true
```

---

```java
" ".isEmpty()
```

Output

```
false
```

---

### isBlank()

Checks only whitespace.

```java
"   ".isBlank()
```

Output

```
true
```

---

Comparison

| Method    | "" | " " |
| --------- | -- | --- |
| isEmpty() | ✅  | ❌   |
| isBlank() | ✅  | ✅   |

---

# 12. Difference between `replace()` and `replaceAll()`

### replace()

Simple character or literal replacement.

```java
String s = "apple";

System.out.println(s.replace('p','x'));
```

Output

```
axxle
```

---

### replaceAll()

Uses Regular Expressions.

```java
String s = "abc123";

System.out.println(s.replaceAll("[0-9]",""));
```

Output

```
abc
```

---

Comparison

| replace  | replaceAll      |
| -------- | --------------- |
| No Regex | Uses Regex      |
| Faster   | Slightly slower |

---

# 13. Reverse a String without library methods

```java
String s = "Programming";

String reverse = "";

for(int i=s.length()-1;i>=0;i--)
{
    reverse += s.charAt(i);
}

System.out.println(reverse);
```

Output

```
gnimmargorP
```

Better approach

```java
char[] arr = s.toCharArray();

int left = 0;
int right = arr.length - 1;

while(left < right)
{
    char temp = arr[left];
    arr[left] = arr[right];
    arr[right] = temp;

    left++;
    right--;
}

System.out.println(new String(arr));
```

---

# 14. Find the first non-repeated character

```java
String s = "swiss";

Map<Character,Integer> map = new LinkedHashMap<>();

for(char c : s.toCharArray())
{
    map.put(c, map.getOrDefault(c,0)+1);
}

for(Map.Entry<Character,Integer> entry : map.entrySet())
{
    if(entry.getValue() == 1)
    {
        System.out.println(entry.getKey());
        break;
    }
}
```

Output

```
w
```

Time Complexity

```
O(n)
```

---

# 15. Check if two Strings are rotations of each other

Example

```
ABCD

CDAB
```

They are rotations.

Logic

```
ABCDABCD

contains(CDAB)
```

Program

```java
String s1 = "ABCD";
String s2 = "CDAB";

boolean result =
        s1.length() == s2.length()
        &&
        (s1 + s1).contains(s2);

System.out.println(result);
```

Output

```
true
```

Time Complexity

```
O(n)
```

---

# Bonus: Advanced String Interview Questions

Here are additional questions commonly asked in interviews (especially for 2–5+ years of experience):

1. What is the difference between `String.intern()` and `new String()`?
2. How is the String Constant Pool implemented internally?
3. Why is `String` suitable as a key in `HashMap`?
4. What happens when you write `String s = null; s.equals("abc");`? How can you avoid a `NullPointerException`?
5. What is the difference between `equals()` and `contentEquals()`?
6. How does `compareTo()` work internally?
7. What are compact strings introduced in Java 9, and how do they reduce memory usage?
8. What is the difference between `substring()`, `subSequence()`, and `slice` (not available in Java)?
9. How can you efficiently concatenate millions of strings?
10. Explain the time complexity of common `String` operations and why repeated concatenation with `+` can lead to quadratic time complexity.
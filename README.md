# Hash Table Implementation using Java

## Overview
This repository contains Java implementations of the **Hash Table** data structure built from scratch without using Java's built-in `HashMap`. The implementations demonstrate how hashing works, how collisions can be handled using **Separate Chaining**, and how common hash table operations such as insertion, searching (frequency counting), and deletion are performed.

## Branch
**dev**

## Programs Included

### 1. Word Frequency Counter using Linked List
This program demonstrates a basic hash table implementation using a singly linked list. It stores words from a sentence and counts the number of occurrences of each word.

**Operations Covered**
- Add a word
- Update frequency of duplicate words
- Display all key-value pairs

---

### 2. Hash Table using Separate Chaining
This program improves the basic implementation by introducing an **array of linked lists** to handle collisions using the **Separate Chaining** technique.

**Operations Covered**
- Generate bucket index using `hashCode()`
- Insert words into appropriate buckets
- Handle collisions using linked lists
- Display bucket-wise contents of the hash table

---

### 3. Hash Table with Remove Operation
This program extends the separate chaining implementation by supporting deletion of keys from the hash table.

**Operations Covered**
- Add key-value pairs
- Remove a key from the hash table
- Handle deletion from the beginning or middle of a linked list
- Display the updated hash table after deletion

---

## Data Structure Used
- Arrays
- Singly Linked Lists
- Hash Table
- Separate Chaining for Collision Resolution

## Hashing Technique
The bucket index is calculated using:

```java
index = Math.abs(key.hashCode()) % SIZE;
```

This distributes keys across buckets while minimizing collisions.

## Example

**Input Paragraph**

```
Paranoids are not paranoid because they are paranoid
but because they keep putting themselves deliberately
into paranoid avoidable situations
```

**Before Removing**

```
Bucket 0
because -> 2

Bucket 3
paranoid -> 3

Bucket 5
avoidable -> 1
```

**After Removing "avoidable"**

```
Bucket 5
(No longer contains "avoidable")
```

*(Actual bucket numbers may vary depending on the hash codes.)*

## Time Complexity

| Operation | Average Case | Worst Case |
|-----------|--------------|------------|
| Insert | O(1) | O(n) |
| Search | O(1) | O(n) |
| Remove | O(1) | O(n) |
| Print | O(n) | O(n) |

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Arrays
- Linked Lists
- Hashing
- Separate Chaining

## Learning Outcomes
- Understand the working of a Hash Table.
- Learn how hash functions generate bucket indices.
- Handle collisions using Separate Chaining.
- Implement insertion, frequency counting, and deletion operations.
- Build core data structures without relying on Java Collections.

## Future Enhancements
- Implement dynamic resizing (rehashing).
- Add search functionality to retrieve a key.
- Support generic key-value pairs using Java Generics.
- Implement open addressing techniques such as Linear Probing and Quadratic Probing.
- Compare the performance of different collision resolution techniques.

---

**Author:** Vaddi Nandini

# Collections Lab

Learn Java collections: **explore** a visualization, **predict** a result, **complete** the code, **run** the tests.

## Prerequisites
- JDK 21 or newer, Maven 3.9+ (or IntelliJ IDEA with its bundled Maven)
- Classes, interfaces, generics basics, `equals`, `Optional`

## Learning order
Each topic has a `TASK.md` in `src/main/java/com/example/collections/<package>/`.

| # | Task | Package | Main idea |
|---|------|---------|-----------|
| 1 | [Shopping list](src/main/java/com/example/collections/shopping/TASK.md) | `shopping` | `ArrayList` |
| 2 | [Music playlist](src/main/java/com/example/collections/playlist/TASK.md) | `playlist` | `LinkedList` |
| 3 | [Undo history](src/main/java/com/example/collections/undo/TASK.md) | `undo` | stack with `ArrayDeque` |
| 4 | [Support requests](src/main/java/com/example/collections/support/TASK.md) | `support` | queue with `ArrayDeque` |
| 5 | [Event registration](src/main/java/com/example/collections/registration/TASK.md) | `registration` | `HashSet`, `equals`/`hashCode` |
| 6 | [Product inventory](src/main/java/com/example/collections/inventory/TASK.md) | `inventory` | `HashMap` |
| 7 | [Appointment calendar](src/main/java/com/example/collections/calendar/TASK.md) | `calendar` | `TreeMap` |
| 8 | [Waiting room](src/main/java/com/example/collections/hospital/TASK.md) | `hospital` | `PriorityQueue` |
| 9 | [Library manager](src/main/java/com/example/collections/library/TASK.md) | `library` | choose yourself |

An **interface** says what you can do (`List`, `Deque`, `Map`). A **class** does it (`ArrayList`, `ArrayDeque`, `HashMap`).
A **data structure** is how the class stores data (array, linked nodes, hash table, tree, heap).

## Run
Run these commands in the `collections-lab` folder.

```bash
mvn compile
```

```bash
mvn test -Dgroups=support
```

Tests for one topic (use the package name):

```bash
mvn test -Dtest='com.example.collections.shopping.*Test'
```

All tests:

```bash
mvn test
```

Run a demo (after `mvn compile`):

```bash
java -cp target/classes com.example.collections.shopping.ShoppingListDemo
```

In IntelliJ IDEA open `collections-lab/pom.xml` as a project, then use the green Run button next to a demo or test.

## Which tests should pass?
- `support` tests check the provided code. They **pass from the start**.
- `exercise` tests check your TODOs. They **fail until you finish the topic**.
  So `mvn test` shows a failed build until all nine topics are done. This is normal.

## Visualizations
They are simplified models, not exact pictures of JVM memory.
- [Collections Visualizer](https://collections-visualizer.vercel.app/)
- [Algo Lab: binary heaps](https://byte-sized-algorithms.vercel.app/#/binary-heaps/1)
- [VisuAlgo: lists, stack, queue, deque](https://visualgo.net/en/list)
- [Python Tutor for Java](https://pythontutor.com/java.html): step through small code snippets and see objects and references.

## Hints
Read a hint only after you try.
1. **Shopping:** `List` already has methods for index, search and removal. `remove(int)` and `remove(Object)` are different.
2. **Playlist:** look at the `Deque` methods that return `null` instead of throwing, and `Optional.ofNullable`.
3. **Undo:** `push`, `peek` and `pop` work on the same end. Which one throws when empty? `pollFirst` does not.
4. **Support:** `peek` and `poll` return `null` for an empty queue.
5. **Registration:** `add` and `remove` of a `Set` return a `boolean`. For `Ticket`, see `java.util.Objects`.
6. **Inventory:** see `putIfAbsent` and `computeIfPresent`. Check the stock before anything else.
7. **Calendar:** see `ceilingEntry`, `subMap` and `values()`. Return a copy.
8. **Waiting room:** `Comparator.comparing(...).thenComparing...` helps. Enums compare in declaration order.
9. **Library:** one collection does not need to do every job. You may sort a copy, or keep a second structure.

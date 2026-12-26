# Ordering, Visibility, and Race Conditions

In multithreading, multiple threads can access and modify shared data. Java does not guarantee that operations happen in the same order as the source code or that one thread immediately sees another thread's changes. These behaviors are separate concepts, and each requires a different solution.

## 1. Ordering

**Ordering** means the actual execution order of operations across threads.

Java can reorder operations when this does not change the behavior of a single thread. However, reordering can make multithreaded code behave unexpectedly because operations in different threads may observe inconsistent states.

A useful rule is that synchronization creates a **happens-before** relationship:

- All actions before the synchronization point are visible to actions after it.
- Their relative order is preserved across threads.

Ordering can be controlled with synchronization, locks, `volatile`, or concurrency utilities.

```java
private volatile boolean ready = false;
private int result = 0;

// Thread 1
result = 42;
ready = true;

// Thread 2
while (!ready) {
    // Wait for the value to become visible.
}
System.out.println(result); // Guaranteed to see 42
```

In this example, writing `ready` after `result` and reading `ready` in another thread establishes a happens-before relationship.

## 2. Visibility

**Visibility** means whether a thread can observe a value written by another thread.

A thread may read a value from a local CPU cache or register instead of the latest value in main memory. This can cause a thread to continue using stale data even after another thread updates the shared variable.

The `volatile` keyword makes reads and writes to a variable visible to all threads and prevents the variable itself from being cached in an inconsistent way.

```java
private volatile boolean running = true;

Thread worker = new Thread(() -> {
    while (running) {
        // Work.
    }
});

worker.start();
running = false;
```

Without `volatile`, the worker might keep seeing `running == true` and continue indefinitely. `volatile` helps with visibility, but it does not make compound operations such as `count++` atomic.

Visibility can also be provided by synchronization:

```java
synchronized (lock) {
    running = false;
}
```

```java
synchronized (lock) {
    boolean currentValue = running;
}
```

## 3. Race Condition

A **race condition** occurs when the correctness of a program depends on the timing or ordering of thread execution.

Race conditions commonly happen when multiple threads access and modify shared mutable data. A typical example is `count++`, which consists of:

1. Read the current value.
2. Add one.
3. Write the new value.

Two threads may read the same value and overwrite each other's update.

```java
class Counter {
    private int count = 0;

    public void increment() {
        count++;
    }
}
```

```java
Counter counter = new Counter();

Thread t1 = new Thread(() -> {
    for (int i = 0; i < 10_000; i++) {
        counter.increment();
    }
});

Thread t2 = new Thread(() -> {
    for (int i = 0; i < 10_000; i++) {
        counter.increment();
    }
});

t1.start();
t2.start();
t1.join();
t2.join();

// The expected result is 20,000, but a race condition may produce a smaller value.
```

The code that accesses a shared resource is called a **critical section**. Protect it so that only one thread can execute it at a time.

```java
class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
```

Alternatives include `synchronized` blocks, `Lock` implementations, and atomic classes such as `AtomicInteger`.

```java
AtomicInteger count = new AtomicInteger();
count.incrementAndGet();
```

## Summary

| Concept | Problem | Common solution |
|---|---|---|
| Ordering | Operations may execute or appear in an unexpected order | Synchronization, `volatile`, locks, happens-before relationships |
| Visibility | A thread may see an outdated value | `volatile` or synchronization |
| Race condition | Concurrent updates can produce incorrect or timing-dependent results | Protect shared data in a critical section with synchronization, locks, or atomic types |

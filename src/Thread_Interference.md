# Thread Interference

**Thread interference** happens when multiple threads access and modify the same mutable data, and their operations overlap in a way that causes updates to be lost or the data to become inconsistent.

It often occurs during a **read-modify-write** operation. For example, `count++` is not one indivisible operation: a thread reads `count`, calculates the incremented value, then writes it back. If two threads read the same value before either writes, both can write the same incremented value. One update is lost.

Thread interference is one possible cause of a **race condition**: the result depends on the timing of the threads.

## Example: Interference can occur

This example starts two threads that each increment a shared counter. The expected final value is `200_000`, but the program may print a smaller value because some increments can be lost. The exact result depends on thread scheduling; interference is possible, not guaranteed on every run.

```java
public class ThreadInterferenceExample {
    private static int count = 0;

    public static void main(String[] args) throws InterruptedException {
        Runnable incrementTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                count++; // Read, increment, and write are not atomic together.
            }
        };

        Thread first = new Thread(incrementTask);
        Thread second = new Thread(incrementTask);

        first.start();
        second.start();

        first.join();
        second.join();

        System.out.println("Expected: 200000");
        System.out.println("Actual:   " + count);
    }
}
```

`join()` ensures the main thread waits for both workers to finish. It does not protect the counter while the workers are incrementing it.

## Prevention 1: Synchronize the critical section

Use `synchronized` to ensure only one thread at a time executes the increment. All threads must use the same counter instance and its synchronized method.

```java
public class SynchronizedCounterExample {
    private static final Counter counter = new Counter();

    public static void main(String[] args) throws InterruptedException {
        Runnable incrementTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                counter.increment();
            }
        };

        Thread first = new Thread(incrementTask);
        Thread second = new Thread(incrementTask);

        first.start();
        second.start();

        first.join();
        second.join();

        System.out.println(counter.getCount()); // Always 200000
    }

    private static class Counter {
        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }
}
```

The synchronized methods use the same object's monitor. This makes each increment atomic relative to other calls to `increment()` and ensures the final read sees the completed updates.

## Prevention 2: Use an atomic variable

For a simple counter, `AtomicInteger` provides an atomic increment operation without writing explicit synchronization:

```java
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounterExample {
    private static final AtomicInteger count = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        Runnable incrementTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                count.incrementAndGet();
            }
        };

        Thread first = new Thread(incrementTask);
        Thread second = new Thread(incrementTask);

        first.start();
        second.start();

        first.join();
        second.join();

        System.out.println(count.get()); // Always 200000
    }
}
```

Use synchronization when an operation involves multiple related steps or values that must be kept consistent. Use atomic classes for simple thread-safe operations on a single value. Declaring a counter `volatile` alone does **not** prevent interference, because `volatile` does not make `count++` atomic.

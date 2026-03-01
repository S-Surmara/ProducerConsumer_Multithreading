package org.example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

class SharedBuffer {
    private final Queue<String> buffer = new LinkedList<>();
    final Semaphore items  = new Semaphore(0);
    final Semaphore spaces;
    final Semaphore mutex  = new Semaphore(1);

    SharedBuffer(int capacity) {
        this.spaces = new Semaphore(capacity);
    }

    void add(String event) { buffer.add(event); }
    String get()           { return buffer.poll(); }
}



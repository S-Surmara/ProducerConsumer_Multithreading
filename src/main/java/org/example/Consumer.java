package org.example;
class Consumer implements Runnable {
    private final String name;
    private final SharedBuffer sharedBuffer;

    Consumer(String name, SharedBuffer sharedBuffer) {
        this.name = name;
        this.sharedBuffer = sharedBuffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                sharedBuffer.items.acquire();          // items.wait()
                sharedBuffer.mutex.acquire();          // mutex.wait()
                String event = sharedBuffer.get();     // event = buffer.get()
                process(event);                        // event.process()
                sharedBuffer.mutex.release();          // mutex.signal()
                sharedBuffer.spaces.release();         // spaces.signal()

            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void process(String event) {
        System.out.println("[" + name + "] Processed: " + event);
    }
}
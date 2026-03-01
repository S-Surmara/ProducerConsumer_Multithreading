package org.example;
class Producer implements Runnable {
    private final String name;
    private final SharedBuffer sharedBuffer;

    Producer(String name, SharedBuffer sharedBuffer) {
        this.name = name;
        this.sharedBuffer = sharedBuffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                String event = waitForEvent(i);        // event = waitForEvent()

                sharedBuffer.spaces.acquire();         // spaces.wait()
                sharedBuffer.mutex.acquire();          // mutex.wait()
                sharedBuffer.add(event);               // buffer.add(event)
                System.out.println("[" + name + "] Produced: " + event);
                sharedBuffer.mutex.release();          // mutex.signal()
                sharedBuffer.items.release();          // items.signal()

            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private String waitForEvent(int id) throws InterruptedException {
        Thread.sleep(100);
        return "Event-" + name + "-" + id;
    }
}

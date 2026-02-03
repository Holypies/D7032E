package networking;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public class ResponseCoordinator {
    private CountDownLatch latch;
    private final Map<Integer, String> responses = new HashMap<>();

    // Prepare to wait for 'n' responses
    public void prepareForResponses(int expectedResponses) {
        this.responses.clear();
        this.latch = new CountDownLatch(expectedResponses);
    }

    // This is the method that blocks the game thread
    public Map<Integer, String> waitForResponses() {
        try {
            if (latch != null) {
                latch.await();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
        return new HashMap<>(responses);
    }

    // Called when a message arrives
    public synchronized void receiveResponse(int clientId, String response) {
        if (!responses.containsKey(clientId)) {
            responses.put(clientId, response);
            if (latch != null) {
                latch.countDown();
            }
        }
    }
}
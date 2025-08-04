import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    Queue<Integer> sharedQueue;
    Integer queueSize;

    SharedResource(Integer queueSize)
    {
        sharedQueue = new LinkedList<>();
        this.queueSize = queueSize;
    }

    public synchronized int produce(Integer i) throws InterruptedException {
        while(sharedQueue.size() == queueSize)
        {
            System.out.println("Queue is full release the queue");
            wait();
        }
        System.out.println("added" + i);
        sharedQueue.add(i);
        notify();
        return queueSize;

    }

    public synchronized int consume() throws InterruptedException {
        while(sharedQueue.isEmpty())
        {
            System.out.println("Noting to read in queue");
            wait();
        }
        System.out.println("remove" + sharedQueue.peek());
        sharedQueue.poll();
        notify();
        return queueSize;

    }
}

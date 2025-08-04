import java.util.concurrent.*;

public class Main {
    /*

    1. It is a collection of thread , Which are available to perform the submitted task.
    2. Once task completed, worker thread get back to Thread Pool and wait for new task to assign.
    3. Threads can be reused.


    Advantage :

    1. Can save thread creation time.
    2. Executor will manage the different state.
    3. Increase the Performance.(Its reduces Context switching because )

    Executor -> ExecutorService -> ThreadPoolExecutor
        It helps us to create customizable threadpool.
    */



    public static void main(String[] args) {

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor
                (2, 4,10, TimeUnit.MINUTES,
                        new ArrayBlockingQueue<>(2),new MyCustomThreadFactory(), new CustomRejectHandler());

        for(int i= 0; i<=6; i++)
        {
            threadPoolExecutor.submit(() -> {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    System.out.println("sleeping");
                }
                System.out.println("Task : "   + Thread.currentThread().getName());
            });
        }
        threadPoolExecutor.shutdown();
    }

}

class MyCustomThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        Thread thread = new Thread(r);
        thread.setPriority(Thread.NORM_PRIORITY);
        thread.setDaemon(false);
        return thread;
    }
}

class CustomRejectHandler implements RejectedExecutionHandler
{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Task rejected : "+  r.toString());
    }
}
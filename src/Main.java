public class Main {
    public static void main(String[] args) {

        SharedResource sharedResource = new SharedResource(3);

        Thread producerThread = new Thread(
                () -> {
                    for(int i =0; i<6 ; i++)
                    {
                        try {
                            sharedResource.produce(i);
                        } catch (InterruptedException e) {
                            System.out.println("Error while producing");
                        }
                    }
                }
        );

        Thread consumerThread = new Thread(
                () -> {
                    for(int i =0; i<6 ; i++)
                    {
                        try {
                            sharedResource.consume();
                        } catch (InterruptedException e) {
                            System.out.println("Error while consming");
                        }
                    }
                }
        );

        producerThread.start();
        consumerThread.start();




    }
}
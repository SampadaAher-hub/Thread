
class MyThread implements Runnable {

    @Override
    public void run() {
        for(int i=1;i<= 10; i++){
            System.out.println("my Thread ="+i);

            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
        }

    }

    public static void main(String[] args) {


        MyThread t = new MyThread();

        Thread thread = new Thread(t);
        MyAnotherThread t2 = new MyAnotherThread();
        thread.start();
        t2.start();

    }
}

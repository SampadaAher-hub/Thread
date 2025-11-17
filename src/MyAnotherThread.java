public class MyAnotherThread extends Thread {

    public void run() {
        for(int i = 10; i >=1;i--) {
        System.out.println("MYAnotherThread="+i);

        try {
            Thread.sleep(1000);
        } catch (Exception e) {
        }
    }
}

        public static void main (String[]args){
            MyAnotherThread t2 = new MyAnotherThread();
            t2.start();
        }


}

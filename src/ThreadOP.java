public class ThreadOP {
    public static void main(String[] args) {
        System.out.println("Program Start");
        int x = 56+98;
        System.out.println("Adding ="+x);
        // main Thread
        Thread t= Thread.currentThread();
        String name = t.getName();
        System.out.println("thread Name ="+name);
        t.setName("Mymain");
        System.out.println("thread name ="+t.getName());
        try{
           Thread.sleep(3000);
        }
        catch (Exception e){

        }
        System.out.println(t.getId());
        System.out.println("Program End");
    }
}

//    while(true){
    //        DownloadFile();
    //        ProcessData();
    //        sendEmail();
    //  THREAD-> Smallest unit of execution of process
    // Task A->Task B ->Task C
    // MultiThreading
    //Task A
    //Task B
    //Task C
    //For Switching CPU Uses cores
 //CPU Uses the thread quickly so feel like threads are working parallel

static class MultiTaskRunnable implements  Runnable{
    private String task;

    public MultiTaskRunnable(String task) {
        this.task = task;
    }

    @Override
    public void run() {
        System.out.println(task + " : Thread is Running");
    }
}

 static class MultiTasks extends Thread{

    private String task;

    public MultiTasks(String task) {
        this.task = task;
    }


     public void run(){
         System.out.println(task +
                 " is being done by "+Thread.currentThread().getName());

         for (int i = 0; i < 10; i++) {
             if(task=="Even" && i%2==0 )
             {
                 System.out.println( i );

             } else if (task=="Odd" && i%2!=0) {
                 System.out.println(i);

             }
         }
     }
}

   public static void main(String[] args) throws InterruptedException {
       System.out.println(Thread.currentThread().getName());
        Thread t1 =new MultiTasks("Odd");
        Thread t2 =new MultiTasks("Even");

       System.out.println("Start Thread : "+t1.getState());
       t1.start();
       t1.join(); //used to terminate or complete the particular thread task.
       System.out.println(t1.getState());
       t2.start();
       t2.join();
       System.out.println(t2.getState());


       Runnable t4=new MultiTaskRunnable("Task 4");
       t4.run();


    }





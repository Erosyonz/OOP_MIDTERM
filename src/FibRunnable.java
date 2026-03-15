public class FibRunnable implements Runnable {

    int n;

    public FibRunnable(int n) {
        this.n = n;
    }


    @Override
    public void run() {
        if(n == 0){
           Main.FibResults[0] = 0;
        }
        if(n == 1){
            Main.FibResults[1] = 1;
        }
            if(n>1){
                try {
                    Thread thr1 = Main.array[n - 1];
                    Thread thr2 = Main.array[n-2];

                    if(thr1.getState() == Thread.State.NEW){
                       thr1.start();
                       thr2.start();
                    }

                    thr1.join();
                    thr2.join();

                    Main.FibResults[n] = Main.FibResults[n-1] + Main.FibResults[n-2];



                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }



    }
}

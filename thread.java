class ThreadOne extends Thread{
    public void run(){
        try{
            int i;
            for(i=1;i<=3;i++){
                System.out.println("from child thread 1:i= "+i);
                Thread.sleep(1500);
            }
        }
        catch(Exception e){
            System.out.println("Exit from class Threadone");
        }
    }

}

class Demo{
        public static void main(String[] args) {
            ThreadOne t1=new ThreadOne();
            t1.start();
        }
    }
/*class mythread extends Thread{
    public void run(){
            for(int i=0;i<3;i++){
                System.out.println("child thread:"+i);
            }
    }
}
public class Demo{
    public static void main(String[] args) {
        mythread t = new mythread();
        t.start();
        for(int i=0;i<3;i++){
            System.out.println("main thread:"+i);
        }
    }
}*/
class mythread extends Thread{
    public void run(){
        try{
            for(int i=0;i<3;i++){
                System.out.println("child thread:"+i);
                Thread.sleep(1000);
            }
        }
        catch(InterruptedException e){
            System.out.println("thread interruptedd");
        }
    }
}
public class Demo{
    public static void main(String[] args) {
        mythread t = new mythread();
        t.start();
        System.out.println(Thread.currentThread());
        }
}
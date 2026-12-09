package JavaFeature.Version21;

public class Demo1 {

    public static void main(String[] args){
        System.out.println("virtual threads...");
        Runnable task =()->{
            System.out.println("Running in : "+Thread.currentThread());
        };
    }
}

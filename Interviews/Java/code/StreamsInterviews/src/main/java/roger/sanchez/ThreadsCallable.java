package roger.sanchez;

import java.util.Random;
import java.util.concurrent.Callable;

public class ThreadsCallable implements Callable {
    @Override
    public Object call() throws Exception {
        //create an instance of the  Random class
        Random obj = new Random();

        //generate a random number between 0-100
        Integer number = obj.nextInt(100);

        //delay thread for some random time
        Thread.sleep(number * 1000);

        //return the object having the generated random number
        return number;
    }
}

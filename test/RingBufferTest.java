import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RingBufferTest {

    @Test
    void checkExceptionEmptyBuffer(){
        var buffer = new RingBuffer(3);
        Assertions.assertThrows(EmptyBufferException.class, buffer::get);
    }

    @Test
    void checkExceptionFullBuffer(){
        var buffer = new RingBuffer(3);
        buffer.put(1);
        buffer.put(2);
        buffer.put(3);
        Assertions.assertThrows(FullBufferException.class, ()->{buffer.put(4);});
    }

    @Test
    void checkGetElement(){
        var buffer = new RingBuffer(3);
        buffer.put(1);
        buffer.put(2);
        buffer.put(3);
        Assertions.assertEquals(1,buffer.get());
    }

    /**
     * * get -> 1     _,2,3
     *  * put 4 ->    4,2,3
     *  * get -> 2     4,_,3
     *  * get -> 3     4,_,_
     *  * get -> 4     _,_,_
     */
    @Test
    void checkPutFourElement(){
        var buffer = new RingBuffer(3);
        buffer.put(1);
        buffer.put(2);
        buffer.put(3);
        buffer.get();
        buffer.put(4);
        buffer.get();
        buffer.get();
        Assertions.assertEquals(4,buffer.get());
    }

    /**
     * * get -> 1     _,2,3
     *  * put 4 ->    4,2,3
     *  * get -> 2     4,_,3
     */
    @Test
    void checkGetSecondElement(){
        var buffer = new RingBuffer(3);
        buffer.put(1);
        buffer.put(2);
        buffer.put(3);
        buffer.get();
        buffer.put(4);
        Assertions.assertEquals(2,buffer.get());
    }

}

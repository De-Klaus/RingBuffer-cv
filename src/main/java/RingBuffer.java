/**
 * 1. FIFO
 * 2. Ring buffer, use all space in the buffer. Throw exception in corner cases:
 * no free space (on put) or data (on get)e.g.
 * created empty buffer with size = 3   _,_,_
 * get -> no data, buffer is empty (exception: non thread-save)
 * put 1 ->     1,_,_
 * put 2 ->     1,2,_
 * put 3 ->     1,2,3
 * put 4 -> buffer is full  (exception: non thread-save)
 * get -> 1     _,2,3
 * put 4 ->    4,2,3
 * get -> 2     4,_,3
 */
public class RingBuffer {

    private final Object[] data;
    private int size;
    private int writeData;
    private int readDate;

    public RingBuffer(int maxBufferSize) {
        data = new Object[maxBufferSize];
    }

    public void put(Object o) {
        if(size>=data.length){
            throw new FullBufferException();
        }
        data[writeData] = o;
        writeData++;
        if (writeData == data.length) {
            writeData = 0;
        }
        size++;
    }

    public Object get() {
        if(size==0) {
            throw new EmptyBufferException();
        }
        var o = data[readDate];
        data[readDate] = null;
        readDate++;
        if (readDate == data.length) {
            readDate = 0;
        }
        size--;
        return o;
    }
}

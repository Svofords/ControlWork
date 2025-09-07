public class Counter  implements AutoCloseable {

    private int count;

    public Counter (){
    }


    public void add() throws Exception{
        count++;
    }

    @Override
    public void close() throws Exception {
        count = 0;
    }
}

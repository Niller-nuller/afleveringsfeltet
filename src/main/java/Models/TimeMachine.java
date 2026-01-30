package Models;

public class TimeMachine {
    private final int id;
    private String name;
    private int capacity;
    private boolean status;

    public TimeMachine(int id, String name, int capacity,boolean status){
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.status = status;
    }
}

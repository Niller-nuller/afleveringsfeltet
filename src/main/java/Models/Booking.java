package Models;

public class Booking {

    private final int id;
    private final int customerId;
    private final int timeMachineId;
    private final int timePeriodId;
    private final int guideId;

    public Booking (int id,int customerId,int timeMachineId, int timePeriodId,int guideId){
        this.id = id;
        this.customerId = customerId;
        this.timeMachineId = timeMachineId;
        this.timePeriodId = timePeriodId;
        this.guideId = guideId;
    }
}

import java.util.Random;

public class Contract_details {

    public enum Difficulty {
        EXPERT,
        HARD,
        MEDIUM,
        LOW
    }

    public enum ContractStatus {
        COMPLETED,
        PENDING,
        ON_HOLD,
        SUSPENDED
    }

    private  int contract_id;
    private String contract_type;
    private String location;
    private double reward;

    private Difficulty difficulty;          // Enum type
    private ContractStatus contract_status;
    // Enum type
    private Hitman assignedHitman;

    //----------- Used to count the Contract_Status(On Hold)---------------------------//
    private int onHoldCount = 0;

    //----------- used to count the Contract_Status(Pending)---------------------------//
    private int pendingCount = 0;



    // ---------Constructor-----------------------------------------------------//
    public Contract_details(int contract_id,
                            String contract_type,
                            String location,
                            double reward,
                            Difficulty difficulty) {

        this.contract_id = contract_id;
        this.contract_type = contract_type;
        this.location = location;
        this.reward = reward;
        this.difficulty = difficulty;
    }

    // ---------------------Getters Methods--------------------------------------------------//
    public int getContract_id() {
        return contract_id;
    }

    public String getContract_type() {
        return contract_type;
    }

    public String getLocation() {
        return location;
    }

    public double getReward() {
        return reward;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public ContractStatus getContract_status() {
        return contract_status;
    }

    // ---------------- Assigned Hitman Getter/Setter ----------------------------------- //

    public void setAssignedHitman(Hitman hitman) {
        this.assignedHitman = hitman;
    }

    public Hitman getAssignedHitman() {
        return assignedHitman;
    }

    //------------------ Get the Contract_status(onhold)-----------------------------------------//
    public int getOnHoldCount() {
        return onHoldCount;
    }

    public void increaseOnHoldCount() {  //----Increase the count(OnHold status)-------------//
        this.onHoldCount++;
    }

    public void setReward(double reward) { //-----Reduce the reward by 10%-----------------//
        this.reward = reward;
    }

    public void setContractStatus(ContractStatus status) { //------------- Set the contract_Status--------------//
        this.contract_status = status;
    }

    //-------------------------------- Get the Contract_Status(pending)---------------------------------------//
    public void increasePendingCount() {
        pendingCount++;
    }

    public int getPendingCount() {
        return pendingCount;
    }



    // ------------------------------------toString() for clean display-----------------------------------//
    @Override
    public String toString() {
        return "Contract_details{" +
                "contract_id=" + contract_id +
                ", contract_type='" + contract_type + '\'' +
                ", location='" + location + '\'' +
                ", reward=" + reward +
                ", difficulty=" + difficulty +
                '}';
    }

    //----------------Generate random status of contract----------------------------------------------------------//
    public void generateRandomStatus() {

        Random random = new Random();

        //---------- Take all enum values into array
        ContractStatus[] statuses = ContractStatus.values();

        //------------------- Pick random one
        this.contract_status = statuses[random.nextInt(statuses.length)];
    }

}

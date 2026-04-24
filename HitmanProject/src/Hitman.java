public class Hitman {

    // ================== Private Fields ================== //
    private final int hitmanId;
    private final String codeName;

    private Level level;
    private double balance;
    private boolean isAlive;
    private String countryOfOrigin;


    private Users_details user;  //---Reference to original users_details----//

    public enum Level {
        CLASS_A,
        CLASS_B,
        CLASS_C,
        CLASS_S,
        ELITE
    }


    //-----------Constructor-----------------------------------------------------------------//
    public Hitman(int hitmanId,
                  String codeName,
                  Level level,
                  double balance,
                  boolean isAlive,
                  String countryOfOrigin,
                  Users_details user) {

        this.hitmanId = hitmanId;
        this.codeName = codeName;
        this.level = level;
        this.balance = balance;
        this.isAlive = isAlive;
        this.countryOfOrigin = countryOfOrigin;
        this.user = user;
    }

    //-------------Getters method---------------------------------------------------------------//
    public int getHitmanId() {
        return hitmanId;
    }

    public String getCodeName() {
        return codeName;
    }

    public Level getLevel() {
        return level;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    public Users_details getUser() {
        return user;
    }

    // ================== toString ================== //
    @Override
    public String toString() {
        return String.format(
                "HitmanID=%d | CodeName=%s | Level=%s | Balance=%.2f | Alive=%b | Country=%s",
                hitmanId, codeName, level, balance, isAlive, countryOfOrigin
        );
    }

    //-----------------Reward(Method) to increase the balance----------------------------------------//
    public void addReward(double rewardAmount) {
        this.balance += rewardAmount;
    }

    //-------------------Level(Upgrade) to levelUp the hitmen------------------------------------------//
    public void upgradeLevel() {

        switch (this.level) {

            case CLASS_A:
                this.level = Level.CLASS_B;
                break;

            case CLASS_B:
                this.level = Level.CLASS_C;
                break;

            case CLASS_C:
                this.level = Level.CLASS_S;
                break;

            case CLASS_S:
                this.level = Level.ELITE;
                break;

            case ELITE:
                System.out.println(codeName + " is already ELITE!");
                break;
        }
    }

    //------------------Downgrade the level of the hitman---------------------------------------//
    public void downgradeLevel() {

        if (this.level == Level.CLASS_A) {
            System.out.println(codeName + " is already at CLASS_A (No Downgrade)");
            return;
        }

        this.level = Level.values()[this.level.ordinal() - 1];
    }
}








import java.util.ArrayList;
import java.util.Random;

public class Contract_management {

    public static void assignContractRandomly(Contract_details contract, ArrayList<Hitman> hitmenList) {

        if (hitmenList.isEmpty()) {
            System.out.println(" No Hitmen available to assign contract!");
            return;
        }

        Random random = new Random();

        //--------------------------Assign Hitman only ONCE
        if (contract.getAssignedHitman() == null) {
            Hitman assignedHitman = hitmenList.get(random.nextInt(hitmenList.size()));
            contract.setAssignedHitman(assignedHitman);
        }

        Hitman assignedHitman = contract.getAssignedHitman();

        //-------------------------Generate Random Status
        contract.generateRandomStatus();

        // ==========================================================
        // LOOP SYSTEM (Max 3 Attempts)
        // ==========================================================

        int attempts = 0;
        while (attempts < 3) {
            attempts++;

            //------------------------ Generate random status
            contract.generateRandomStatus();

            System.out.println("\n================ Contract Attempt " + attempts + " =================");
            System.out.println("Contract ID      : " + contract.getContract_id());
            System.out.println("Assigned Hitman  : " + assignedHitman.getCodeName());
            System.out.println("Reward           : " + contract.getReward());
            System.out.println("Status Generated : " + contract.getContract_status());

            // =======================================================
            //  CASE 1: COMPLETED → Reward + Level Upgrade
            // =======================================================

            if (contract.getContract_status() == Contract_details.ContractStatus.COMPLETED) {

                System.out.println("\n Contract Completed Successfully!");

                assignedHitman.addReward(contract.getReward());
                assignedHitman.upgradeLevel();

                System.out.println(" Reward Added : " + contract.getReward());
                System.out.println(" New Balance  : " + assignedHitman.getBalance());
                System.out.println(" New Level    : " + assignedHitman.getLevel());

                return;
            }

            // =======================================================
            //  CASE 2: ON_HOLD → Retry Only 2 Times (10% Reduction)
            // =======================================================

            if (contract.getContract_status() == Contract_details.ContractStatus.ON_HOLD) {

                if (attempts <= 2) {
                    System.out.println("\n Contract On Hold! Retrying...");
                    contract.setReward(contract.getReward() * 0.90);
                    continue;
                }

                //------------ Third time → Suspended
                System.out.println("\n On Hold 3 Times → Contract Suspended!");
                contract.setContractStatus(Contract_details.ContractStatus.SUSPENDED);
                return;
            }

            // =======================================================
            //  CASE 3: PENDING → Retry Only 2 Times (20% Reduction)
            // =======================================================

            if (contract.getContract_status() == Contract_details.ContractStatus.PENDING) {

                if (attempts == 1) {
                    System.out.println("\n Pending Attempt 1 → Reward Reduced 20%");
                    contract.setReward(contract.getReward() * 0.80);
                    continue;
                }

                if (attempts == 2) {
                    System.out.println("\n Pending Attempt 2 → Reward Reduced 20%");
                    contract.setReward(contract.getReward() * 0.80);
                    System.out.println("⬇ Hitman Downgraded!");
                    assignedHitman.downgradeLevel();
                    continue;
                }

                // -------------Third Pending → Suspended
                System.out.println("\n Pending 3 Times → Contract Suspended!");
                contract.setContractStatus(Contract_details.ContractStatus.SUSPENDED);
                return;
            }

            // =======================================================
            //  CASE 4: SUSPENDED → Stop Immediately
            // =======================================================

            if (contract.getContract_status() == Contract_details.ContractStatus.SUSPENDED) {
                System.out.println("\n Contract Already Suspended. No Reward.");
                return;
            }
        }
    }

    //------------------- Displaying the final hitmen list---------------------------------------------------------//
    public static void displayHitmenList(ArrayList<Hitman> hitmenList) {
        System.out.printf("%-10s %-20s %-12s %-12s %-10s %-15s\n",
                "HitmanID", "CodeName", "Level", "Balance", "Alive", "Country");

        System.out.println("--------------------------------------------------------------------------");

        for (Hitman h : hitmenList) {

            System.out.printf("%-10d %-20s %-12s %-12.2f %-10b %-15s\n",
                    h.getHitmanId(),
                    h.getCodeName(),
                    h.getLevel(),
                    h.getBalance(),
                    h.isAlive(),
                    h.getCountryOfOrigin()
            );
        }
        System.out.println("--------------------------------------------------------------------------");
    }
}

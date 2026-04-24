import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Hitman> hitmenList = new ArrayList<>();
        ArrayList<Contract_details> contractList = new ArrayList<>();
        int choice;
        do {

            System.out.println("\n================ HITMAN MANAGEMENT SYSTEM ================");
            System.out.println("1. Recruit New Hitman");
            System.out.println("2. View All Hitmen");
            System.out.println("3. Add New Contract");
            System.out.println("4. View All Contracts");
            System.out.println("5. Assign Contracts Randomly");
            System.out.println("6. View Completed Hitmen Report");
            System.out.println("0. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    recruitHitman(sc, hitmenList);
                    break;

                case 2:
                    displayHitmen(hitmenList);
                    break;

                case 3:
                    addContract(sc, contractList);
                    break;

                case 4:
                    displayContracts(contractList);
                    break;

                case 5:
                    assignContracts(hitmenList, contractList);
                    break;

                case 6:
                    Contract_management.displayHitmenList(hitmenList);
                    break;

                case 0:
                    System.out.println("\nExiting System... Goodbye Agent ");
                    break;

                default:
                    System.out.println(" Invalid Choice! Try Again.");
            }
        } while (choice != 0);
        sc.close();
    }


    public static void recruitHitman(Scanner sc, ArrayList<Hitman> hitmenList) {

        System.out.println("\n========== Recruit New Hitman ==========");

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter User Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Occupation: ");
        String occupation = sc.nextLine();

        System.out.print("Enter Country: ");
        String country = sc.nextLine();

        System.out.print("Enter Survival Skill: ");
        String survivalSkill = sc.nextLine();

        System.out.print("Enter Fighting Skill: ");
        String fightingSkill = sc.nextLine();

        System.out.print("Enter Training Duration (example: 10 Months): ");
        String trainingDuration = sc.nextLine();

        Users_details user = new Users_details(
                id, name, occupation, country,
                survivalSkill, fightingSkill, trainingDuration
        );

        Hitman hitman = Hitman_RecruitmentDetails.recruitUser(user);

        if (hitman != null) {
            hitmenList.add(hitman);
        }
    }

    public static void displayHitmen(ArrayList<Hitman> hitmenList) {

        System.out.println("\n========== All Hitmen List ==========");

        if (hitmenList.isEmpty()) {
            System.out.println(" No Hitmen Recruited Yet!");
            return;
        }

        System.out.printf("%-10s %-20s %-10s %-10s %-10s %-15s\n",
                "HitmanID", "CodeName", "Level", "Balance", "Alive", "Country");

        System.out.println("----------------------------------------------------------------");

        for (Hitman h : hitmenList) {
            System.out.printf("%-10d %-20s %-10s %-10.2f %-10b %-15s\n",
                    h.getHitmanId(),
                    h.getCodeName(),
                    h.getLevel(),
                    h.getBalance(),
                    h.isAlive(),
                    h.getCountryOfOrigin()
            );
        }
    }


    public static void addContract(Scanner sc, ArrayList<Contract_details> contractList) {

        System.out.println("\n========== Add New Contract ==========");

        System.out.print("Enter Contract ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Contract Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Reward Amount: ");
        double reward = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Difficulty (EXPERT / HARD / MEDIUM / LOW): ");
        String diffInput = sc.nextLine().toUpperCase();

        Contract_details.Difficulty difficulty = Contract_details.Difficulty.valueOf(diffInput);

        Contract_details contract = new Contract_details(id, type, location, reward, difficulty);

        contractList.add(contract);

        System.out.println(" Contract Added Successfully...!");
    }

    public static void displayContracts(ArrayList<Contract_details> contractList) {

        System.out.println("\n========== All Contracts List ==========");

        if (contractList.isEmpty()) {
            System.out.println(" No Contracts Available Yet!");
            return;
        }

        System.out.printf("%-10s %-15s %-15s %-10s %-10s\n",
                "ID", "Type", "Location", "Reward", "Difficulty");

        System.out.println("------------------------------------------------------------");

        for (Contract_details c : contractList) {
            System.out.printf("%-10d %-15s %-15s %-10.2f %-10s\n",
                    c.getContract_id(),
                    c.getContract_type(),
                    c.getLocation(),
                    c.getReward(),
                    c.getDifficulty()
            );
        }
    }

    public static void assignContracts(ArrayList<Hitman> hitmenList, ArrayList<Contract_details> contractList) {

        System.out.println("\n========== Assigning Contracts ==========");

        if (hitmenList.isEmpty()) {
            System.out.println(" No Hitmen Available!");
            return;
        }

        if (contractList.isEmpty()) {
            System.out.println(" No Contracts Available!");
            return;
        }

        for (Contract_details contract : contractList) {
            Contract_management.assignContractRandomly(contract, hitmenList);
        }

        System.out.println("\n All Contracts Assigned Successfully!");
    }
}




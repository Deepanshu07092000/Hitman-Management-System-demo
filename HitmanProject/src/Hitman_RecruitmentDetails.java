import java.util.Random;

public class Hitman_RecruitmentDetails {


    public static Hitman recruitUser(Users_details user) {

        //-------------Checking the eligibility of the user based on training months---------------------------------//
        if (!user.isEligibleForHitman()) {
            System.out.println(user.getUserName() + " is NOT eligible for recruitment.");
            return null;
        }

        //--------------Assigning the hitmen Details---------------------------------------------------------------//

        int hitmanId = generateHitmanId();
        String codeName = generateCodeName(hitmanId, user.getUserName());
        Hitman.Level level = Hitman.Level.CLASS_A;
        double balance = 0.0;
        boolean isAlive = true;
        String countryOfOrigin = user.getCountry();


        //--------------------- Create Hitman object--------------------------------------------------------------//
        Hitman newHitman = new Hitman(
                hitmanId,
                codeName,
                level,
                balance,
                isAlive,
                countryOfOrigin,
                user
        );
        System.out.println("\n Recruitment Successful!");
        System.out.println("Welcome Agent: " + newHitman.getCodeName());
        return newHitman;
    }

    //---------------------- Generate random Hitman ID
    private static int generateHitmanId() {
        return new Random().nextInt(9000) + 1000; // 1000–9999
    }

    //------------------ Generate the code name for hitmen
    private static String generateCodeName(int hitmanId, String userName) {

        Random random = new Random();

        // -------Step 1: Generate 2 random uppercase letters
        char firstLetter = (char) ('A' + random.nextInt(26));
        char secondLetter = (char) ('A' + random.nextInt(26));

        String letters = "" + firstLetter + secondLetter;

        // -----------Step 2: Extract first 3 digits of hitmanId
        String idPart = String.valueOf(hitmanId).substring(0, 3);

        // -----------Step 3: Take first name only
        String firstName = userName.split(" ")[0];

        //------------ Step 4: Take first 4 letters safely
        String shortName;
        if (firstName.length() >= 4) {
            shortName = firstName.substring(0, 4);
        } else {
            shortName = firstName; // if name is shorter than 4 letters
        }
        //-------------- Step 5: Final CodeName format
        return letters + "-" + idPart + "-" + shortName;
    }

}





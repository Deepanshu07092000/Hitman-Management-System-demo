public class Users_details {

    // ================== Private Fields (Encapsulation) ================== //
    private int user_id;
    private String user_name;
    private String occupation;
    private String country;
    private String survival_skill;
    private String fighting_skill;
    private String duration_of_training;


        //--------Constructor----------------------------------------//
        public Users_details(int user_id,
                             String user_name,
                             String occupation,
                             String country,
                             String survival_skill,
                             String fighting_skill,
                             String duration_of_training) {

            this.user_id = user_id;
            this.user_name = user_name;
            this.occupation = occupation;
            this.country = country;
            this.survival_skill = survival_skill;
            this.fighting_skill = fighting_skill;
            this.duration_of_training = duration_of_training;
        }

    // ================== Getters (Read Access Only) ================== //
    public int getUserId() {
        return user_id;
    }

    public String getUserName() {
        return user_name;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getCountry() {
        return country;
    }

    public String getSurvivalSkill() {
        return survival_skill;
    }

    public String getFightingSkill() {
        return fighting_skill;
    }

    public String getDurationOfTraining() {
        return duration_of_training;
    }


    //------------------------- ================== Business Logic Methods ================== //

    //----- Extract training months from string (example: "10 Months")
    public int getTrainingMonths() {
        return Integer.parseInt(duration_of_training.replaceAll("[^0-9]", ""));
    }

    //------ Eligibility Check
    public boolean isEligibleForHitman() {
        return getTrainingMonths() > 8;
    }

//    // ================== Display Methods (Public vs Private Info) ================== //
//
//    // Public profile before recruitment
//    public void showPublicProfile() {
//        System.out.println("\n====== User Public Profile ======");
//        System.out.println("User Name   : " + user_name);
//        System.out.println("Occupation  : " + occupation);
//        System.out.println("Country     : " + country);
//    }
//
//    // Private profile after recruitment (more detailed)
//    public void showPrivateProfile() {
//        System.out.println("\n====== User Confidential Profile ======");
//        System.out.println("Survival Skill : " + survival_skill);
//        System.out.println("Fighting Skill : " + fighting_skill);
//        System.out.println("Training       : " + duration_of_training);
//    }



    //--------toString method to display the details--------------------//

    @Override
    public String toString() {
        return "\nUsers_details {" +
                "\n   User ID = " + user_id +
                "\n   Name = '" + user_name + '\'' +
                "\n   Occupation = '" + occupation + '\'' +
                "\n   Country = '" + country + '\'' +
                "\n   Survival Skill = '" + survival_skill + '\'' +
                "\n   Fighting Skill = '" + fighting_skill + '\'' +
                "\n   Training Duration = '" + duration_of_training + '\'' +
                "\n}";
    }

}



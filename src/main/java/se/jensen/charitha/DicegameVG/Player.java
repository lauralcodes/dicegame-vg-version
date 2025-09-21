package se.jensen.charitha.DicegameVG;

public class Player {
        private String firstName;
        private String lastName;
        private int score = 0;


    public void setFirstName(String firstName) {
        if (firstName.trim().equals("")){
            throw new IllegalArgumentException("First name cannot be empty");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if( lastName.trim().equals("")){
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        this.lastName = lastName;
    }


        public int getScore() {
        return score;
    }

        public void addToScore(int score) {
        this.score = this.score + score;
    }

        public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

}

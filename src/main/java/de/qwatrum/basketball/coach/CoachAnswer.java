package de.qwatrum.basketball.coach;

import java.util.Random;

public class CoachAnswer {

    public static String getAnswer() {
        Random random = new Random();

        String answer = "New Drill:\n";

        String[] shooting_elements = {" shots from the free throw line", " three pointers", " corner threes", " close range shot in the zone", " left layups", " right layups", " one legged from shots"};
        String[] dribbling_elements = {"Full court sprints while dribbling", "Dribbling with 2 balls", "Between the legs practice", "Behind the back practice", "Fast and low dribbling"};

        String[] passing_elements = {" full court passes", " floor passes"};
        String[] plays_elements = {"Fast break", "Five out", "Triangle", "Cube", "Block and Roll", "Block and Fill"};
        String[] playing_elements = {"3v2", "5v5", "1v1"};
        String[] type = {"Horse", "King of the Court", "Line drill"};

        answer += "- "+random.nextInt(2, 20) + shooting_elements[random.nextInt(shooting_elements.length)] + "\n";
        answer += "- " + dribbling_elements[random.nextInt(dribbling_elements.length)] + "\n";
        answer += "- "+random.nextInt(2, 20) + passing_elements[random.nextInt(passing_elements.length)] + "\n";
        answer += "- " + plays_elements[random.nextInt(plays_elements.length)] + "\n";
        answer += "- " + playing_elements[random.nextInt(playing_elements.length)] + "\n";
        answer += "- " + type[random.nextInt(type.length)] + "\n";

        return answer;
    }
}

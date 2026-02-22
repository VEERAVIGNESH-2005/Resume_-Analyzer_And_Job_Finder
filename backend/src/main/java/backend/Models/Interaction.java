package backend.Models;

import lombok.Data;

@Data
public class Interaction {

    private String questionText;
    private String userAnswer;

    private int score;
    private String feedback;

    private boolean followUp;
}

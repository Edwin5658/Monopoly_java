package java.model.dice;

import javafx.beans.property.SimpleIntegerProperty;

import java.util.Random;

public class Dice {
    private final Random random = new Random();
    private final SimpleIntegerProperty diceOneRoll;
    private final SimpleIntegerProperty diceTwoRoll;
    private final int diceMinValue = 1;
    private final int diceMaxValue = 6;

    public Dice() {
        diceOneRoll = new SimpleIntegerProperty(0);
        diceTwoRoll = new SimpleIntegerProperty(0);
    }

    public int roll() {
        diceOneRoll.set(random.nextInt(diceMinValue, diceMaxValue + 1));
        diceTwoRoll.set(random.nextInt(diceMinValue, diceMaxValue + 1));

        return getDiceRollTotal();
    }

    public SimpleIntegerProperty getDiceOneRoll() {
        return diceOneRoll;
    }

    public SimpleIntegerProperty getDiceTwoRoll() {
        return diceTwoRoll;
    }

    public int getDiceRollTotal() {
        return diceOneRoll.add(diceTwoRoll).intValue();
    }

    public boolean isDoubles() {
        return diceOneRoll.getValue().equals(diceTwoRoll.getValue());
    }

    @Override
    public String toString() {
        return diceOneRoll.getValue()+" + "+diceTwoRoll.getValue()+" = "+getDiceRollTotal();
    }
}

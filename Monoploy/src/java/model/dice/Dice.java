package java.model.dice;

import javafx.beans.property.SimpleIntegerProperty;

import java.util.Random;

public class Dice {
    private final Random random = new Random();
    private final SimpleIntegerProperty dieOneRoll;
    private final SimpleIntegerProperty dieTwoRoll;
    private final int dieMinValue = 1;
    private final int dieMaxValue = 6;

    public Dice() {
        diceOneRoll = new SimpleIntegerProperty(0);
        diceTwoRoll = new SimpleIntegerProperty(0);
    }

    public int roll() {
        diceOneRoll.set(random.nextInt(dieMinValue, dieMaxValue + 1));
        diceTwoRoll.set(random.nextInt(dieMinValue, dieMaxValue + 1));

        return getDieRollTotal();
    }

    public SimpleIntegerProperty getDieOneRoll() {
        return diceOneRoll;
    }

    public SimpleIntegerProperty getDieTwoRoll() {
        return diceTwoRoll;
    }

    public int getDieRollTotal() {
        return diceOneRoll.add(diceTwoRoll).intValue();
    }

    public boolean isDoubles() {
        return diceOneRoll.getValue().equals(diceTwoRoll.getValue());
    }

    @Override
    public String toString() {
        return diceOneRoll.getValue()+" + "+diceTwoRoll.getValue()+" = "+getDieRollTotal();
    }
}
package java.model.board.squares;

import java.model.dice.Dice;
import java.model.player.Player;

public class Utility extends Square implements Ownable {   
    private final int purchasePrice;
    private Player owner;

    public Utility(String name, int position) {
        super(name, position);
        this.purchasePrice = 150;
        this.owner = null;
    }

    @Override
    public int getRent() {        
        throw new UnsupportedOperationException("Method not supported without arguments.");
    }

    public int getRent(Dice dice) {
        dice.roll();
        if (owner.getNumberOfOwnedUtilities() > 1) {
            return 10 * dice.getDieRollTotal();
        }
        return 4 * dice.getDieRollTotal();
    }

    @Override
    public boolean isOwned() {
        return owner != null;
    }

    @Override
    public int getPurchasePrice() {
        return purchasePrice;
    }

    public Player getOwner() {
        return owner;
    }

    @Override
    public void setOwner(Player player) {
        owner = player;
    }

    @Override
    public String toString() {
        String ownerText = (owner == null) ? "---" : owner.getName();
        return getName() + System.lineSeparator() + System.lineSeparator() +
                "Owner: " + ownerText + System.lineSeparator() +
                "Rent 1: $(dice * 4)" + System.lineSeparator() +
                "Rent 2: $(dice * 10)" + System.lineSeparator() +
                "Purchase price: $" + purchasePrice;
    }
}

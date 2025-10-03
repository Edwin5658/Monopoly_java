package java.model.board.squares;

import java.model.player.Player;

public interface Ownable {
    int getRent();
    boolean isOwned();
    int getPurchasePrice();
    Player getOwner();
    void setOwner(Player player);
}

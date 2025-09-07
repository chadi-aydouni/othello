package esi.atl.g43729.othello.model.opponents;

import esi.atl.g43729.othello.model.Position;
import java.util.List;

/**
 * Strategy : CPU playing randomly.
 *
 * @author Aydouni Chadi - 43729
 */
public class RandomStrategy implements ComputerStrategy {

    /**
     * Gives the position that will be played according to the strategy.
     *
     * @param playablePositions a list of playable positions and score.
     * @return the position that will be played according to the strategy.
     */
    @Override
    public Position givePosition(List<PositionScore> playablePositions) {
        int random = (int) (Math.random() * ((playablePositions.size() - 1) + 1));
        return playablePositions.get(random).getPosition();
    }

}

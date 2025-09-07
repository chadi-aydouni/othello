package esi.atl.g43729.othello.model.opponents;

import esi.atl.g43729.othello.model.Position;
import java.util.List;

/**
 * Interface of the CPU strategy.
 *
 * @author Aydouni Chadi - 43729
 */
public interface ComputerStrategy {

    /**
     * Gives the position that will be played according to the strategy.
     *
     * @param playablePositions a list of playable positions and score.
     * @return the position that will be played according to the strategy.
     */
    public Position givePosition(List<PositionScore> playablePositions);
}

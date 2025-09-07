package esi.atl.g43729.othello.model.opponents;

import esi.atl.g43729.othello.model.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Strategy : CPU playing optimally.
 *
 * @author Aydouni Chadi - 43729
 */
public class BestStrategy implements ComputerStrategy {

    /**
     * Gives the position that will be played according to the strategy.
     *
     * @param playablePositions a list of playable positions and score.
     * @return the position that will be played according to the strategy.
     */
    @Override
    public Position givePosition(List<PositionScore> playablePositions) {
        int bestAmount = 1;
        List<Position> finalPositions = new ArrayList<>();

        // On récupère les meilleures positions.
        for (PositionScore positionScore : playablePositions) {
            int amountDiscs = positionScore.getAmountDiscs();
            if (bestAmount < amountDiscs) {
                bestAmount = amountDiscs;
                finalPositions.clear();
                finalPositions.add(positionScore.getPosition());
            } else if (bestAmount == amountDiscs) {
                finalPositions.add(positionScore.getPosition());
            }
        }
        // On en choisit une au hasard parmi elles.
        int random = (int) (Math.random() * ((finalPositions.size() - 1) + 1));
        return finalPositions.get(random);
    }

}

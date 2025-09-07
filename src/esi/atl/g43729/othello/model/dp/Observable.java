package esi.atl.g43729.othello.model.dp;

/**
 * Interface of a subject in an "Observer DP".
 *
 * @author Aydouni Chadi - 43729
 */
public interface Observable {

    /**
     * Adds an observer that observes the subject.
     *
     * @param obs an observer.
     */
    public void registerObserver(Observer obs);

    /**
     * Removes an observer that observes the subject.
     *
     * @param obs an observer
     */
    public void removeObserver(Observer obs);

    /**
     * Notifies all observers of a change.
     */
    public void notifyObservers();
}

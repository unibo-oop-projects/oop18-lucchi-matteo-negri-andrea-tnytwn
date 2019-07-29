package model.objectives;

import model.game.Game;

/**
 * Interface of an Achievement.
 */
public interface Achievement {
    /**
     * The method return the type of the achievement.
     * @return
     *          the type of the achievement
     */
    AchievementType getType();

    /**
     * The method return the status of the Achievement.
     * @return
     *          true:   if the Achievements is unlock
     *          false:  if the Achievements is lock
     */
    boolean isUnlock();

    /**
     * The method unlock the Achievement.
     */
    void unlock();

    /**
     * 
     * @param game
     *          class with information about the required items
     */
    void onNotify(Game game);
}

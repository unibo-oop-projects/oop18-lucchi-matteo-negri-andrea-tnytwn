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
     * 
     * @return
     *          the name of the achievement
     */
    String getName();

    /**
     * The method return the status of the Achievement.
     * @return
     *          true:   if the Achievements is unlock
     *          false:  if the Achievements is lock
     */
    boolean isUnlock();

    /**
     * 
     * @param game
     *          class with information about the required items
     * @return
     *          LOCK:   if the Achievements isn't unlocked
     *          UNLOCK: if the Achievements is unlocked
     */
    AchievementStatus onNotify(Game game);
}

package model.objectives;

import model.game.Game;

/**
 * This class is used to create and handle an Achievement.
 */
public class AchievementImpl implements Achievement {

    private final String name;
    private final Demand request;
    private boolean status;
    private final AchievementType type;

    /**
     * The constructor of an Achievement.
     * @param name
     *          the name of the Achievement
     * @param request
     *          the items requested to unlock the Achievement
     * @param type
     *          the type of the Achievement
     */
    public AchievementImpl(final String name, final Demand request, final AchievementType type) {
        this.name = name;
        this.request = request;
        this.type = type;
        this.status = false;
    }

    /*
     * (non-Javadoc)
     * @see model.objectives.Achievement#getType()
     */
    @Override
    public AchievementType getType() {
        return this.type;
    }

    /*
     * (non-Javadoc)
     * @see model.objectives.Achievement#isUnlock()
     */
    @Override
    public boolean isUnlock() {
        return this.status;
    }

    /*
     * (non-Javadoc)
     * @see model.objectives.Achievement#unlock()
     */
    @Override
    public void unlock() {
        this.status = true;
    }

    /*
     * (non-Javadoc)
     * @see model.objectives.Achievement#onNotify(model.game.Game)
     */
    @Override
    public void onNotify(Game game) {
        // TODO Auto-generated method stub
        
    }
}

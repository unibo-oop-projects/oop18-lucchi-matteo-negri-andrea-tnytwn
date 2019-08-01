package model.achievements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import model.buildings.BuildingName;
import model.demand.DemandFactory;
import model.demand.DemandFactoryImpl;
import model.resources.ResourceType;


/**
 *
 */
public final class AchievementCreatorUtils {

    private AchievementCreatorUtils() {
    }

    /**
     * 
     * @return
     *          list of reachable achievements
     */
    public static List<Achievement> createListOfAchievements() {
        final List<Achievement> achievements = new ArrayList<>();
        final DemandFactory demandCreator = new DemandFactoryImpl();
        final AchievementFactory achievementCreator = new AchievementFactoryImpl();
        final Map<ResourceType, Integer> resTmp = new HashMap<>();
        final Map<BuildingName, Integer> bldTmp = new HashMap<>();

        /*
         * Creation of "Città popolata" achievement
         */
        resTmp.put(ResourceType.PEOPLE, Integer.valueOf(100));
        achievements.add(achievementCreator.createAchievement("Città popolata",
                demandCreator.createDemandOfResources(resTmp.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))),
                AchievementType.RESOURCES));
        /*
         * Creation of "Servizi per tutti!" achievement
         */
        bldTmp.put(BuildingName.OSPEDALE, Integer.valueOf(1));
        bldTmp.put(BuildingName.STAZIONE_POLIZIA, Integer.valueOf(1));
        bldTmp.put(BuildingName.VIGILI_DEL_FUOCO, Integer.valueOf(1));
        achievements.add(achievementCreator.createAchievement("Servizi per tutti!",
                demandCreator.createDemandOfBuildings(bldTmp.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))),
                AchievementType.BUILDINGS));

        return achievements;
    }
}

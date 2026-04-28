package services;

import java.util.ArrayList;
import java.util.List;

public class Driver {

    private List<Achievement> achievements;

    public Driver() {
        achievements = new ArrayList<>();
    }

    public void addAchievement(Achievement achievement) {
        achievements.add(achievement);
    }

    public void removeAchievement(int index) {
        if (index >= 0 && index < achievements.size()) {
            achievements.remove(index);
        }
    }

    public Achievement getAchievement(int index) {
        if (index >= 0 && index < achievements.size()) {
            return achievements.get(index);
        }
        return null;
    }

    public void replaceAchievement(int index, Achievement achievement) {
        if (index >= 0 && index < achievements.size()) {
            achievements.set(index, achievement);
        }
    }

    public int achievementCount() {
        return achievements.size();
    }

    public String listAchievements() {
        String list = "";
        for (Achievement achievement : achievements) {
            list += achievement.getTitle() + " " + achievement.getGrade() + "\n";
        }
        return list;
    }

}

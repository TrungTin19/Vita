package vn.edu.tdmu.vita.utils;

import android.content.Context;
import vn.edu.tdmu.vita.database.HealthDao;
import vn.edu.tdmu.vita.models.User;

public final class HydrationGoal {
    private HydrationGoal() {}

    public static int fromCategory(String category) {
        if ("Thiếu cân".equals(category)) return 1500;
        if ("Bình thường".equals(category)) return 2000;
        if ("Thừa cân".equals(category) || category.startsWith("Béo phì")) return 2500;
        return 0;
    }

    public static int daily(Context context, User user) {
        if (user == null) return forUserGoal(0);
        Float latest = new HealthDao(context).getLatestWeight(user.getId());
        float weight = BMICalculator.currentWeight(latest, user.getBaseWeightKg());
        String category = BMICalculator.calculateAndClassify(weight, user.getHeightCm(),
                user.getBmiStandard(), user.getBirthYear(), DateTimeUtils.getCurrentYear()).getCategory();
        int goal = fromCategory(category);
        return goal > 0 ? goal : forUserGoal(user.getWaterGoalMl());
    }

    public static int forUserGoal(int goal) { return goal > 0 ? goal : 2000; }
}

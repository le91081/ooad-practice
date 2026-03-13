package strategy;

import individual.Individual;

import java.util.Comparator;

public class HabitBasedStrategy implements MatchMakingStrategy {

    @Override
    public Comparator<Individual> getComparator(Individual me) {
        return Comparator.comparingInt((Individual ind) -> countCommonHabits(me, ind)).reversed();
    }

    private int countCommonHabits(Individual me, Individual ind) {
        String[] myHabits = me.getHabits().split(",");
        String[] indHabits = ind.getHabits().split(",");
        int count = 0;
        for (String myHabit : myHabits) {
            for (String indHabit : indHabits) {
                if (myHabit.trim().equalsIgnoreCase(indHabit.trim())) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

}

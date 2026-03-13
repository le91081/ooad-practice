package strategy;

import individual.Individual;

import java.util.Comparator;
import java.util.List;

public interface MatchMakingStrategy {

    Comparator<Individual> getComparator(Individual me);

    default Individual match(Individual me, List<Individual> individualList) {
        return individualList.stream()
                .filter(individual -> individual != me)
                .min(getComparator(me))
                .orElse(null);
    }

}

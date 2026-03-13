package strategy;

import individual.Individual;

import java.util.Comparator;

public class DistanceBasedStrategy implements MatchMakingStrategy {

    @Override
    public Comparator<Individual> getComparator(Individual me) {
        return Comparator.comparingDouble(ind -> me.getCoord().calculateDistance(ind.getCoord()));
    }

}

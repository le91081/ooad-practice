package strategy;

import individual.Individual;

import java.util.Comparator;

public class ReverseStrategyDecorator implements MatchMakingStrategy {

    private final MatchMakingStrategy wrappedStrategy;

    public ReverseStrategyDecorator(MatchMakingStrategy wrappedStrategy) {
        this.wrappedStrategy = wrappedStrategy;
    }

    @Override
    public Comparator<Individual> getComparator(Individual me) {
        return wrappedStrategy.getComparator(me).reversed();
    }


}

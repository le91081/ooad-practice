import individual.Individual;
import strategy.MatchMakingStrategy;

import java.util.ArrayList;
import java.util.List;

public class MatchMakingSystem {

    private List<Individual> individuals;
    private MatchMakingStrategy strategy;

    public MatchMakingSystem(MatchMakingStrategy strategy) {
        this.strategy = strategy;
        this.individuals = new ArrayList<>();
    }

    public void addIndividuals(List<Individual> individuals) {
        this.individuals = individuals;
    }

    public void setStrategy(MatchMakingStrategy strategy) {
        this.strategy = strategy;
    }

    public Individual match(Individual me) {
        return strategy.match(me, individuals);
    }


}

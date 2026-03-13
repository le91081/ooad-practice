import individual.Coord;
import individual.Gender;
import individual.Individual;
import strategy.MatchMakingStrategy;
import strategy.ReverseStrategyDecorator;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        MatchMakingStrategy distanceBasedStrategy = new strategy.HabitBasedStrategy();

        MatchMakingSystem system = new MatchMakingSystem(distanceBasedStrategy);

        Individual me = new Individual(Gender.MALE, 25, "Hello", "打排球, 玩遊戲, 吃美食", new Coord(0, 0));
        Individual candidateA = new Individual(Gender.FEMALE, 24, "A", "打排球, 玩遊戲, 吃美食", new Coord(10, 10));
        Individual candidateB = new Individual(Gender.FEMALE, 22, "B", "打籃球, 吃美食", new Coord(1, 1));
        Individual candidateC = new Individual(Gender.FEMALE, 26, "C", "打籃球", new Coord(10, 10));

        System.out.println(me);
        System.out.println(candidateA);
        System.out.println(candidateB);
        System.out.println(candidateC);

        system.addIndividuals(List.of(me, candidateA, candidateB, candidateC));

        Individual matched = system.match(me);
        System.out.println("Matched individual: " + matched);

        system.setStrategy(new ReverseStrategyDecorator(distanceBasedStrategy));

        Individual reverseMatched = system.match(me);
        System.out.println("Reverse matched individual: " + reverseMatched);
    }
}
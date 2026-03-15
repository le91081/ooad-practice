import individual.Coord;
import individual.Gender;
import individual.Individual;
import strategy.HabitBasedStrategy;
import strategy.MatchMakingStrategy;
import strategy.ReverseStrategyDecorator;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 建立系統並預設距離先決配對策略
        MatchMakingStrategy distanceBasedStrategy = new strategy.DistanceBasedStrategy();
        MatchMakingSystem system = new MatchMakingSystem(distanceBasedStrategy);

        // 建立對象列表並加入至系統中
        Individual me = new Individual(Gender.MALE, 25, "Hello", "打排球, 玩遊戲, 吃美食", new Coord(0, 0));
        Individual candidateA = new Individual(Gender.FEMALE, 24, "A", "打排球, 玩遊戲, 吃美食", new Coord(20, 10));
        Individual candidateB = new Individual(Gender.FEMALE, 22, "B", "打籃球, 吃美食", new Coord(1, 1));
        Individual candidateC = new Individual(Gender.FEMALE, 26, "C", "打籃球", new Coord(10, 5));
        system.addIndividuals(List.of(me, candidateA, candidateB, candidateC));

        // 依照距離先決策略配對對象
        Individual matched = system.match(me);
        System.out.println("Distance based matched individual: " + matched);

        // 將距離先決策略設置為反向策略並配對對象
        system.setStrategy(new ReverseStrategyDecorator(distanceBasedStrategy));
        Individual reverseMatched = system.match(me);
        System.out.println("Reverse distance based matched individual: " + reverseMatched);

        // 依照興趣先決策略配對對象
        HabitBasedStrategy habitBasedStrategy = new HabitBasedStrategy();
        system.setStrategy(habitBasedStrategy);
        matched = system.match(me);
        System.out.println("Habits based matched individual: " + matched);

        // 依照興趣先決策略設置為反向策略並配對對象
        system.setStrategy(new ReverseStrategyDecorator(habitBasedStrategy));
        reverseMatched = system.match(me);
        System.out.println("Habits distance based matched individual: " + reverseMatched);

    }
}
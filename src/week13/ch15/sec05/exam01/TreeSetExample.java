package week13.ch15.sec05.exam01;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> scores = new TreeSet<>();
        scores.add(87);
        scores.add(98);
        scores.add(75);
        scores.add(95);
        scores.add(80);

        for (Integer score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();

        System.out.println("Min Score : " + scores.first());
        System.out.println("Max Score : " + scores.last());
        System.out.println("Higher Score than 95 : " + scores.lower(95));
        System.out.println("Lower Score than 95 : " + scores.higher(95));
        System.out.println("95 또는 바로 아래 점수 : " + scores.floor(95));
        System.out.println("85 또는 바로 위의 점수 : " + scores.ceiling(85));

        NavigableSet<Integer> descendingScores = scores.descendingSet();
        for (Integer score : descendingScores) {
            System.out.print(score + " ");
        }
        System.out.println();

        NavigableSet<Integer> rangeSet = scores.tailSet(80, true);
        for (Integer score : rangeSet) {
            System.out.print(score + " ");
        }
        System.out.println();

        rangeSet = scores.subSet(80, true, 90, false);
        for (Integer score : rangeSet) {
            System.out.print(score + " ");
        }
    }
}

package week13.ch15.sec02.exam01;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Board> list = new ArrayList<>();

        list.add(new Board("윤성우의 열혈 자바 프로그래밍", "JDK-8 기반 Java Programming 참고서", "운성우"));
        list.add(new Board("너의 췌장을 먹고싶어", "시한부 인생의 히로인과 달달한 인연, 그리고 반전 스토리", "스미노 요루"));
        list.add(new Board("바다가 들리는 편의점", "바다 소리가 들리는 편의점에서 일어나는 일상 이야기", "마치다 소노코"));
        list.add(new Board("스튜어트 미적분학", "대학교 미적분학 단골 교재!", "제임스, 스튜어트"));

        int size = list.size();
        System.out.println("list size: " + size);
        System.out.println();

        Board board = list.get(2);
        System.out.println(board.getSubject() + ", " + board.getContent() + ", " + board.getWriter());
        System.out.println();

        for(Board b : list) {
            System.out.println(b.getSubject() + ", " + b.getContent() + ", " + b.getWriter());
        }
        System.out.println();

        list.remove(2);
        list.remove(2);

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getSubject() + ", " + list.get(i).getContent() + ", " + list.get(i).getWriter());
        }
    }
}

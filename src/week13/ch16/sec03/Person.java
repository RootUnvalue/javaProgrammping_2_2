package week13.ch16.sec03;


public class Person {
    String name, job, word;

    void action1(Workable workable) {
        workable.work(name, job);
    }

    void action2(Speakable speakable) {
        speakable.speak(word);
    }
}

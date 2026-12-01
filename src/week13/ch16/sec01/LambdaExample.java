package week13.ch16.sec01;

public class LambdaExample {
    public static void main(String[] args){
        action((x,y) -> {
           int result = x + y;
            System.out.println("result : " + result);
        });

        action((x, y) -> {
            System.out.println("result : " + (x-y));
        });

    }

    static void action(Calculable cals) {
        int x = 10;
        int y = 4;
        cals.calculate(x,y);
    }
}

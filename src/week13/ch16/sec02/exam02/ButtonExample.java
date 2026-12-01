package week13.ch16.sec02.exam02;

class Button implements ClickListener{
    Button() {

    }

    void setClickListener(ClickListener clickListener) {
        clickListener.click();
    }

    @Override
    public void click() {

    }
}

interface ClickListener {
    void click();
}

public class ButtonExample {
    public static void main(String[] args) {

        Button btnOk = new Button();

        btnOk.setClickListener(() -> {
            System.out.println("오케이 클릭");
        });

        btnOk.click();

        Button btnCancel = new Button();
        btnCancel.setClickListener(() -> {
            System.out.println("캔슬 클릭");
        });

        btnCancel.click();
    }
}

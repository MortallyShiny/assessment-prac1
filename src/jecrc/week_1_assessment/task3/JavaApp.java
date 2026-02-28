package jecrc.week_1_assessment.task3;

public class JavaApp {

    public void run() {

        MobilePhone phone = new MobilePhone(50);

        phone.charge(30);
        phone.use(20);

        phone.display();
    }
}

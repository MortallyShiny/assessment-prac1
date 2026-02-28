package jecrc.week_1_assessment.task5;

public class JavaApp {

    public void run() {

        Subscription sub = new Subscription();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        sub.calculateRevenue(tier, addons, yearly, referrals);
    }
}

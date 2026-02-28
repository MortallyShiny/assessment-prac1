package jecrc.week_1_assessment.task5;

public class Subscription {

    public double calculateRevenue(String tier) {

        if (tier.equals("BASIC")) {
            return 3000;
        } else if (tier.equals("PRO")) {
            return 8000;
        } else if (tier.equals("ENTERPRISE")) {
            return 20000;
        }

        return 0;
    }

    public double calculateRevenue(String tier, String[] addons) {

        double base = calculateRevenue(tier);
        double addonTotal = 0;

        for (String addon : addons) {

            if (addon.equals("STORAGE")) {
                addonTotal += 2000;
            } else if (addon.equals("SUPPORT")) {
                addonTotal += 5000;
            } else if (addon.equals("AI-MODULE")) {
                addonTotal += 12000;
            }
        }

        return base + addonTotal;
    }

    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = calculateRevenue(tier);
        double addonTotal = 0;

        for (String addon : addons) {

            if (addon.equals("STORAGE")) {
                addonTotal += 2000;
            } else if (addon.equals("SUPPORT")) {
                addonTotal += 5000;
            } else if (addon.equals("AI-MODULE")) {
                addonTotal += 12000;
            }
        }

        double subtotal = base + addonTotal;

        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
        }

        double afterDiscount = subtotal - discount;

        double referralBonus = referrals * 500;

        double finalRevenue = afterDiscount + referralBonus;

        System.out.println("Base = " + (int)base);
        System.out.println("Addons = 2000 + 12000 = " + (int)addonTotal);
        System.out.println("Subtotal = " + (int)subtotal);
        System.out.println("Yearly discount = " + (int)discount);
        System.out.println("After discount = " + (int)afterDiscount);
        System.out.println("Referrals = +" + (int)referralBonus);
        System.out.println("Final Revenue = " + (int)finalRevenue);

        return finalRevenue;
    }
}

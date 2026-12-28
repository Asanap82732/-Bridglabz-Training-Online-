public class delivery {
    public static void main(String[] args) {

        boolean fragile = true;
        boolean perishable = false;
        boolean express = true;
        int distance = 250;

        int score = 0;

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String priority;

        if (score >= 80) {
            priority = "Tier-1 Urgent";
        } else if (score >= 40) {
            priority = "Tier-2 Fast";
        } else {
            priority = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score);
        System.out.println("Delivery Priority: " + priority);
    }
}
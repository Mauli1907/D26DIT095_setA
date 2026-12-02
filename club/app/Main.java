package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] m = new Membership[4];

        m[0] = new BasicMembership("Asha", 2);
        m[1] = new BasicMembership("Ravi");
        m[2] = new PremiumMembership("Meera", 7);
        m[3] = new PremiumMembership("Karan", 12);

       for (Membership mem : m) {
            System.out.println(
                    "Created: " + mem.receipt());
        }

        try {

            Membership temp = new BasicMembership("Tina", 0);

        } catch (InvalidDurationException e) {

            System.out.println(
                    "Rejected: " + e.getMessage());
        }

        processFreeze(m[2], 20);
        processFreeze(m[2], 15);
        processFreeze(m[3], 30);
        processFreeze(m[0], 10);

        double total = 0;

        for (Membership mem : m) {
            total += mem.totalFee();
        }

    }

    private static void processFreeze(
            Membership m, int days) {

        if (m instanceof Freezable) {

            try {

                ((Freezable) m).freeze(days);

                System.out.println(
                        m.getName()
                        + ": frozen "
                        + days
                        + " day(s)");

            } catch (FreezeLimitException e) {

                System.out.println(
                        m.getName()
                        + ": "
                        + e.getMessage());
            }

        } else {

            System.out.println(
                    m.getName()
                    + ": freezing not available for "
                    + m.type());
        }
    }
}
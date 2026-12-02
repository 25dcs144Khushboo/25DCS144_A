
package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        int[] freezeRequests = {20, 15, 30, 10};

        for (int i = 0; i < members.length; i++) {

            Membership member = members[i];

            if (member instanceof Freezable) {

                Freezable freezable = (Freezable) member;

                try {
                    freezable.freeze(freezeRequests[i]);

                    System.out.println(
                            member.getName() + ": frozen "
                                    + freezeRequests[i] + " day(s)."
                    );

                } catch (FreezeLimitException e) {
                    System.out.println(
                            member.getName() + ": " + e.getMessage()
                    );
                }

            } else {
                System.out.println(
                        member.getName() + ": freezing not available for "
                                + member.type()
                );
            }
        }

        double total = 0;

        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}

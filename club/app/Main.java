package club.app;

import club.model.Membership;
import club.model.BasicMembership;
import club.model.PremiumMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;

public class Main
{   
    public static void main(String[] args) 
{
        Membership[] members=new Membership[4];

        members[0]=new BasicMembership("Asha", 3);
        members[1]=new BasicMembership("Ravi");
        members[2]=new PremiumMembership("Meera", 6);
        members[3]=new PremiumMembership("Karan", 12);

        for (int i=0;i<members.length;i++)
        {
            System.out.println("Created: "+members[i].receipt());
        }

        try
        {
            Membership tina=new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e)
        {
            System.out.println("Rejected: "+e.getMessage());
        }

        String[] names =
        {"Meera", "Meera", "Karan", "Asha"};
        int[] freezeRequests =
        {20, 15, 30, 10};
        int[] memberIndexes =
        {2, 2, 3, 0};

        for (int i=0;i<freezeRequests.length;i++)
            {
            Membership member=members[memberIndexes[i]];
            if (member instanceof Freezable)
                {
                Freezable freezable=(Freezable) member;
                try
                {
                    freezable.freeze(freezeRequests[i]);
                    System.out.println(names[i]+": frozen "+freezeRequests[i]+" day(s)");
                } catch (FreezeLimitException e)
                {
                    System.out.println(names[i]+": "+e.getMessage());
                }
            } else
                {
                System.out.println(names[i]+": freezing not available for "+member.type());
            }
        }

        double total=0;
        for (int i=0;i<members.length;i++)
            {
            total=total+members[i].totalFee();
        }

        System.out.println("Memberships created: "+Membership.getCreated());
        System.out.println("Total fees: Rs. "+String.format("%.2f", total));
    }
}


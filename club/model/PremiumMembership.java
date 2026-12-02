package club.model;

public class PremiumMembership extends Membership implements Freezable
{
    private int frozenDays;

    public PremiumMembership(String name,int months)
    {
        super(name,months);
        frozenDays=0;
    }

    public PremiumMembership(String name)
    {
        this(name,1);
    }

    public String type()
    {
        return "PREMIUM";
    }

    protected double monthlyFee()
    {
        return 2500;
    }

    public double totalFee()
    {
        double total=super.totalFee();
        if(months>=6)
            {
            total=total-(total*0.10);
        }
        return total;
    }

    public void freeze(int days) throws FreezeLimitException
    {
        int daysLeft=MAX_FREEZE_DAYS-frozenDays;
        if(frozenDays+days>MAX_FREEZE_DAYS)
            {
            throw new FreezeLimitException("freeze limit exceeded,only "+daysLeft+" days left");
        }
        frozenDays=frozenDays+days;
    }

    public int getFrozenDays()
    {
        return frozenDays;
    }
}


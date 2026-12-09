package Task1;

public class Hero {
    private MoveStrategy currentStrategy;
    private int mana;
    private double totalTime;

    public Hero(MoveStrategy initialStrategy, int mana) {
        this.currentStrategy = initialStrategy;
        this.mana = mana;
        this.totalTime = 0;
    }

    // true when the hero really moved
    public boolean move(Point from, Point to) {
        System.out.println("Hero moves from " + from + " to " + to + " by: " + currentStrategy.getClass().getSimpleName());

        int manaNeeded = currentStrategy.getManaCost(from, to);
        if (manaNeeded > mana) {
            System.out.println("Not enough mana: " + manaNeeded + " needed, only " + mana + " left");
            return false;
        }

        currentStrategy.execute(from, to);

        double timeNeeded = currentStrategy.getTimeCost(from, to);
        mana -= manaNeeded;
        totalTime += timeNeeded;

        System.out.printf("Cost: %.1f time units and %d mana. Total time: %.1f, mana left: %d%n", timeNeeded, manaNeeded, totalTime, mana);
        return true;
    }

    public void setMoveStrategy(MoveStrategy newStrategy) {
        this.currentStrategy = newStrategy;
        System.out.println("Hero movement strategy changed to: " + newStrategy.getClass().getSimpleName());
    }

    public void restoreMana(int amount) {
        mana += amount;
        System.out.println("Hero restores " + amount + " mana, now: " + mana);
    }

    public MoveStrategy getCurrentStrategy() {
        return currentStrategy;
    }

    public int getMana() {
        return mana;
    }

    public double getTotalTime() {
        return totalTime;
    }
}

package Task1;

public class RideHorse implements MoveStrategy {
    private static final double TIME_PER_UNIT = 2.0;
    private static final int MANA_PER_UNIT = 0;

    @Override
    public void execute(Point from, Point to) {
        System.out.println("Hero rides a horse from " + from + " to " + to);
    }

    @Override
    public double getTimeCost(Point from, Point to) {
        return from.distanceTo(to) * TIME_PER_UNIT;
    }

    @Override
    public int getManaCost(Point from, Point to) {
        return (int) Math.ceil(from.distanceTo(to) * MANA_PER_UNIT);
    }
}

package Task1;

// Strategy pattern: movement algorithm is a separate object
public interface MoveStrategy {
    void execute(Point from, Point to);

    double getTimeCost(Point from, Point to);

    int getManaCost(Point from, Point to);
}

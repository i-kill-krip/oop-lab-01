package Task1;

public class Main {
    public static void main(String[] args) {
    	// Route A -> B -> C -> D -> E, the movement method changes on every move
        Point pointA = new Point(0, 0);
        Point pointB = new Point(10, 0);
        Point pointC = new Point(30, 0);
        Point pointD = new Point(30, 40);
        Point pointE = new Point(30, 90);

        Hero hero = new Hero(new Walk(), 100);
        hero.move(pointA, pointB);

        hero.setMoveStrategy(new RideHorse());
        hero.move(pointB, pointC);

        hero.setMoveStrategy(new Fly());
        hero.move(pointC, pointD);

        // Try to teleport, not enough mana. Restore and try again.
        hero.setMoveStrategy(new Teleport());
        hero.move(pointD, pointE);
        hero.restoreMana(50);
        hero.move(pointD, pointE);

        System.out.printf("Total movement time: %.1f time units, mana left: %d%n", hero.getTotalTime(), hero.getMana());
    }
}

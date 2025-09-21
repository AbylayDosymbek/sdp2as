public class FootballFactoryDemo {

    public static void main(String[] args) {
        PlayerCreator gkCreator = new GoalkeeperCreator();
        Player gk = gkCreator.createPlayer();
        System.out.println("Created: " + gk.role());

        PlayerCreator defCreator = new DefenderCreator();
        Player def = defCreator.createPlayer();
        System.out.println("Created: " + def.role());

        PlayerCreator midCreator = new MidfielderCreator();
        Player mid = midCreator.createPlayer();
        System.out.println("Created: " + mid.role());

        PlayerCreator strCreator = new StrikerCreator();
        Player str = strCreator.createPlayer();
        System.out.println("Created: " + str.role());
    }

    interface Player {
        String role();
    }

    static class Goalkeeper implements Player {
        public String role() { return "Goalkeeper"; }
    }

    static class Defender implements Player {
        public String role() { return "Defender"; }
    }

    static class Midfielder implements Player {
        public String role() { return "Midfielder"; }
    }

    static class Striker implements Player {
        public String role() { return "Striker"; }
    }

    abstract static class PlayerCreator {
        public abstract Player createPlayer();
    }

    static class GoalkeeperCreator extends PlayerCreator {
        public Player createPlayer() { return new Goalkeeper(); }
    }

    static class DefenderCreator extends PlayerCreator {
        public Player createPlayer() { return new Defender(); }
    }

    static class MidfielderCreator extends PlayerCreator {
        public Player createPlayer() { return new Midfielder(); }
    }

    static class StrikerCreator extends PlayerCreator {
        public Player createPlayer() { return new Striker(); }
    }
}

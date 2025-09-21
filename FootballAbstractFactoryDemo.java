public class FootballAbstractFactoryDemo {

    public static void main(String[] args) {
        TeamFactory nationalFactory = new NationalTeamFactory();
        assembleTeam(nationalFactory);

        System.out.println();

        TeamFactory clubFactory = new ClubTeamFactory();
        assembleTeam(clubFactory);
    }

    static void assembleTeam(TeamFactory factory) {
        System.out.println("Team: " + factory.teamName());
        Coach coach = factory.createCoach();
        Player player = factory.createPlayer();
        Kit kit = factory.createKit();
        System.out.println("Coach: " + coach.name() + " | Tactic: " + coach.tactic());
        System.out.println("Player: " + player.role() + " | Skill: " + player.skill());
        System.out.println("Kit: " + kit.colors() + " | Sponsor: " + kit.sponsor());
    }

    interface Coach {
        String name();
        String tactic();
    }

    interface Player {
        String role();
        String skill();
    }

    interface Kit {
        String colors();
        String sponsor();
    }

    interface TeamFactory {
        Coach createCoach();
        Player createPlayer();
        Kit createKit();
        String teamName();
    }

    static class NationalCoach implements Coach {
        public String name() { return "Evgeniy Ulshin"; }
        public String tactic() { return "Defensive strategy with counter-attacks"; }
    }

    static class NationalPlayer implements Player {
        public String role() { return "Ramazan Bagdat"; }
        public String skill() { return "Strong stamina and aerial power"; }
    }

    static class NationalKit implements Kit {
        public String colors() { return "Yellow & Black"; }
        public String sponsor() { return "1XBET"; }
    }

    static class ClubCoach implements Coach {
        public String name() { return "Hans Dieter Flick"; }
        public String tactic() { return "High press and offside traps"; }
    }

    static class ClubPlayer implements Player {
        public String role() { return "Frenkie de Jong"; }
        public String skill() { return "Creative passing and ball control"; }
    }

    static class ClubKit implements Kit {
        public String colors() { return "Red & Dark Blue"; }
        public String sponsor() { return "Spotify"; }
    }

    static class NationalTeamFactory implements TeamFactory {
        public Coach createCoach() { return new NationalCoach(); }
        public Player createPlayer() { return new NationalPlayer(); }
        public Kit createKit() { return new NationalKit(); }
        public String teamName() { return "National Team Of Kazakhstan"; }
    }

    static class ClubTeamFactory implements TeamFactory {
        public Coach createCoach() { return new ClubCoach(); }
        public Player createPlayer() { return new ClubPlayer(); }
        public Kit createKit() { return new ClubKit(); }
        public String teamName() { return "FC Barcelona"; }
    }
}

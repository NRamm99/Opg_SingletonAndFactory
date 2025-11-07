import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        // Logger logger = Logger.getInstance();
        // logger.log("Hello, World!");

        // WorldLeader worldLeader = WorldLeader.getInstance();
        // worldLeader.makeSpeech();

        // WorldLeader worldLeader2 = WorldLeader.getInstance();
        // worldLeader2.makeSpeech();

        // System.out.println(worldLeader == worldLeader2);

        factoryPattern();
    }

    public static void factoryPattern() {
        ArrayList<MagicalCreature> magicalCreatures = new ArrayList<>();
        magicalCreatures.add(MagicalCreatureFactory.createMagicalCreature("Dragon"));
        magicalCreatures.add(MagicalCreatureFactory.createMagicalCreature("Unicorn"));

        for (MagicalCreature magicalCreature : magicalCreatures) {
            magicalCreature.performMagic();
        }
    }
}

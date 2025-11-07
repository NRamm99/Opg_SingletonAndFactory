public class MagicalCreatureFactory {

    public static MagicalCreature createMagicalCreature(String creatureType) {
        if (creatureType.equals("Dragon")) {
            return new Dragon();
        } else if (creatureType.equals("Unicorn")) {
            return new Unicorn();
        }
        return null;
    }
}

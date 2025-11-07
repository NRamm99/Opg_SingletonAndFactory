public class WorldLeader {
    static WorldLeader instance;

    private WorldLeader() {
    }

    static WorldLeader getInstance() {
        if (instance == null) {
            instance = new WorldLeader();
        }
        return instance;
    }

    public void makeSpeech() {
        System.out.println("I am the world leader and I am making a speech");
    }

}

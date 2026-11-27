package Abstract;

public abstract class TestCase implements Reportable{
    private final String id;
    private final int duration;

    public TestCase(String id, int duration) {
        this.id = id;
        this.duration = duration;
    }

    public final String getId() {
        return id;
    }

    public final int getDuration() {
        return duration;
    }
}
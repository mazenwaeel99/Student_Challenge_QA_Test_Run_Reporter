package Abstract;

public class UiTest extends TestCase{
    private final int visibility;
    public UiTest(String id, int duration, int visibility){
        super(id, duration);
        this.visibility = visibility;

    }
    @Override
    public String getType(){
        return "UI";
    }
    @Override
    public boolean isPassed(){
        return (visibility == 1 && Reportable.withinTimeLimit(getDuration()));
    }
}

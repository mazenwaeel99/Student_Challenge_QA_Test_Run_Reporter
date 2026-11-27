package Abstract;

public class ApiTest extends TestCase{
    private final int statusCode;
    public ApiTest(String id, int duration, int statusCode){
        super(id, duration);
        this.statusCode = statusCode;
    }

    @Override
    public String getType(){
        return "API";
    }
    @Override
    public boolean isPassed(){
        return (statusCode >= 200 && statusCode <= 299 && Reportable.withinTimeLimit(getDuration()));
        }
    }


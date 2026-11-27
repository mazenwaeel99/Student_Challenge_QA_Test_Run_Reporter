package Abstract;

public interface Reportable {
    String getId();
    String getType();
    boolean isPassed();
    final int MAX_DURATION = 5;

    default String formatLine(){
        String status;
        if (isPassed()){
            status = "PASS";
        }else status = "FAIL";
        return getId()+ " "+ getType()+ " "+ status;
    }
    static boolean withinTimeLimit(int duration){
        return duration <= MAX_DURATION;
}
}

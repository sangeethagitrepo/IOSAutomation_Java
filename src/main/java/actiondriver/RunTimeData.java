package actiondriver;

public class RunTimeData {

    private static RunTimeData instance;
    private String randomMobile;
    private String givenMobile;

    private RunTimeData() {}

    public static RunTimeData getInstance() {
        if (instance == null) {
            instance = new RunTimeData();
        }
        return instance;
    }
    public String getRandomMobile() {
        return randomMobile;
    }

    public void setRandomMobile(String randomMobile) {
        this.randomMobile = randomMobile;
    }

    public String getGivenMobileData() {
        return givenMobile;
    }

    public void setGivenMobileData(String givenMobile) {
        this.givenMobile = givenMobile;
    }

}

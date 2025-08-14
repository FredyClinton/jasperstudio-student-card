package beans;

public class StudentDetails {
    private  String name;
    private  String advisor;
    private  String year;
    private  String gradingPeriod;

    public StudentDetails(String name, String advisor, String year, String gradingPeriod) {
        this.name = name;
        this.advisor = advisor;
        this.year = year;
        this.gradingPeriod = gradingPeriod;
    }

    public StudentDetails() {
        super();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdvisor() {
        return advisor;
    }

    public void setAdvisor(String advisor) {
        this.advisor = advisor;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getGradingPeriod() {
        return gradingPeriod;
    }

    public void setGradingPeriod(String gradingPeriod) {
        this.gradingPeriod = gradingPeriod;
    }
}

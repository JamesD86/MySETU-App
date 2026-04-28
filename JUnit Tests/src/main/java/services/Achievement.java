package services;

public class Achievement {

    private String title;
    private String moduleName;
    private String grade;
    private String dateAwarded;

    public Achievement(String title, String moduleName, String grade, String dateAwarded) {
        this.title = title;
        this.moduleName = moduleName;
        this.grade = grade;
        this.dateAwarded = dateAwarded;
    }

    public String getTitle() {
        return title;
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getGrade() {
        return grade;
    }

    public String getDateAwarded() {
        return dateAwarded;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setDateAwarded(String dateAwarded) {
        this.dateAwarded = dateAwarded;
    }

    @Override
    public String toString() {
        return title + " - " + moduleName + " - " + grade + " - " + dateAwarded;}
}

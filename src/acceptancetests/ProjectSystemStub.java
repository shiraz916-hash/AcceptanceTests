package acceptancetests;

public class ProjectSystemStub implements ProjectSystemBridge {

    private String registrationError;

    @Override
    public String addProject(String name, String description,
                             int hours, String firstName,
                             String lastName, String email,
                             String phone, String organization) {
        return "P001";
    }

    @Override
    public String registerProject(String projectCode,
                                  String[] studentIds,
                                  String supervisor) {

        registrationError = null;

        if (studentIds.length > 2) {
            registrationError = "Maximum two students per project";
            return null;
        }

        return "ACCESS001";
    }

    @Override
    public String getProjectStatus(String projectCode) {
        return "Under Review";
    }

    @Override
    public String getRegistrationError() {
        return registrationError;
    }
}
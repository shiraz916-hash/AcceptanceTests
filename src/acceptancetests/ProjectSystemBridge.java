package acceptancetests;

public interface ProjectSystemBridge {

    String addProject(String name, String description,
                      int hours, String firstName,
                      String lastName, String email,
                      String phone, String organization);

    String registerProject(String projectCode,
                           String[] studentIds,
                           String supervisor);

    String getProjectStatus(String projectCode);

    String getRegistrationError();
}
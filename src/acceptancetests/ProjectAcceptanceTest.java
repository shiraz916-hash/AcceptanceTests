package acceptancetests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectAcceptanceTest {

    private ProjectSystemBridge bridge;

    @BeforeEach
    public void setUp() {
        setBridge(new ProjectSystemStub());
    }

    public void setBridge(ProjectSystemBridge bridge) {
        this.bridge = bridge;
    }

    @Test
    public void testAddProjectSuccessfully() {

        String code = bridge.addProject(
            "Library System",
            "Book loan management",
            200,
            "Dani",
            "Cohen",
            "dani@example.com",
            "0500000000",
            "College"
        );

        assertNotNull(code);
        assertFalse(code.isEmpty());
        assertNotNull(bridge.getProjectStatus(code));
    }

    @Test
    public void testRegisterSuccessfully() {

        String[] students = {
            "123456782", "234567892"
        };

        String accessCode = bridge.registerProject(
            "P001", students, "Yossi Levi"
        );

        assertNotNull(accessCode);
        assertFalse(accessCode.isEmpty());
    }

    @Test
    public void testRegisterThreeStudents() {

        String[] students = {
            "123456782", "234567892", "345678902"
        };

        String accessCode = bridge.registerProject(
            "P001", students, "Yossi Levi"
        );

        assertNull(accessCode);
        assertEquals(
            "Maximum two students per project",
            bridge.getRegistrationError()
        );
    }

    @Test
    public void testUniqueProjectCodes() {

        String code1 = bridge.addProject(
            "Library System", "Book management",
            200, "Dani", "Cohen",
            "dani@example.com", "0500000000",
            "College"
        );

        String code2 = bridge.addProject(
            "Parking System", "Parking management",
            150, "Dani", "Cohen",
            "dani@example.com", "0500000000",
            "College"
        );

        assertNotNull(code1);
        assertNotNull(code2);
        assertNotEquals(code1, code2);
    }
}
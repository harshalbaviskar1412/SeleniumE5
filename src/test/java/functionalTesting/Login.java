package functionalTesting;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.LoginBase;
import com.crm.FileUtility.ReadingSpecificDataFromExcel;
import com.crm.POM.LoginPOM;

@Listeners(com.crm.Listners.LoginListner.class)
public class Login extends LoginBase {

    LoginPOM lp;

    // TC 1 : Login with valid username and valid password
    @Test
    public void tc_001_validLogin() throws EncryptedDocumentException, IOException {
        lp = new LoginPOM(driver);

        String username = ReadingSpecificDataFromExcel.readingSpecificData(1, 0, "PracticeSheet", "Sheet1");
        String password = ReadingSpecificDataFromExcel.readingSpecificData(1, 1, "PracticeSheet", "Sheet1");

        lp.username(username);
        lp.password(password);
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    // TC 2 : Login with invalid username and valid password
    @Test
    public void tc_002_invalidUsername() {
        lp = new LoginPOM(driver);

        lp.username("WrongUser");
        lp.password("admin123");
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC 3 : Login with valid username and invalid password
    @Test
    public void tc_003_invalidPassword() {
        lp = new LoginPOM(driver);

        lp.username("Admin");
        lp.password("wrong123");
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC 4 : Login with invalid username and invalid password
    @Test
    public void tc_004_invalidCredentials() {
        lp = new LoginPOM(driver);

        lp.username("Admin123");
        lp.password("admin1234");
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC 5 : Login with empty username and empty password
    @Test
    public void tc_005_emptyCredentials() {
        lp = new LoginPOM(driver);

        lp.username("");
        lp.password("");
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC 6 : Login with empty username
    @Test
    public void tc_006_emptyUsername() {
        lp = new LoginPOM(driver);

        lp.username("");
        lp.password("admin123");
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC 7 : Login with empty password
    @Test
    public void tc_007_emptyPassword() {
        lp = new LoginPOM(driver);

        lp.username("Admin");
        lp.password("");
        lp.login_button();

        Assert.assertTrue(driver.getCurrentUrl().contains("auth/login"));
    }

    // TC 8 : Verify Forgot Password link is clickable
    @Test
    public void tc_008_forgotPasswordLink() {
        lp = new LoginPOM(driver);

        lp.forgetPassword();

        Assert.assertTrue(driver.getCurrentUrl().contains("requestPasswordResetCode"));
    }

    // TC 9 : Verify login button is enabled
    @Test
    public void tc_009_loginButtonEnabled() {
        lp = new LoginPOM(driver);

        Assert.assertTrue(lp.login_button.isEnabled());
    }

    // TC 10 : Verify login page title
    @Test
    public void tc_010_verifyTitle() {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("OrangeHRM"));
    }
}

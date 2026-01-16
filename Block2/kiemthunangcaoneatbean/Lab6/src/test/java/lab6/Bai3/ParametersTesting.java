package lab6.Bai3;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersTesting {
    
    @Parameters({ "BrowserName" })
    @Test
    public void OpenBrowser(@Optional("chrome")String BrowserName) {
        System.out.println("Brownser passed as-: " + BrowserName);
    }

    @Parameters({ "UserName", "Passcode" })
    @Test
    public void fillLoginForm(@Optional("demo") String UserName, @Optional("Password") String Passcode) {
        System.out.println("Parameters for User Name passed as-: " + UserName);
        System.out.println("Parameters for Passcode passed as-: " + Passcode);
    }
}

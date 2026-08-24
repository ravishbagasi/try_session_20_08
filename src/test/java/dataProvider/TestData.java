package dataProvider;

import org.testng.annotations.DataProvider;

public class TestData {
	
	@DataProvider(name = "loginData")
	public Object[][] getLoginData() {
		
		return new Object[][] {
			
			{"student", "Password123" },
			{"teacher", "Password789" }
			
		};
	}

}

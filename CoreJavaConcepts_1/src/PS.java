import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class PS {

	public void doThis() {
		// TODO Auto-generated method stub
		System.out.println("PS : i am here");
		
	}
	@BeforeMethod
	public void beforeRun() {
		System.out.println("PS : run me first");
	}
	@AfterMethod
	public void afterRun() {
		System.out.println("PS : run me last");
	}

}

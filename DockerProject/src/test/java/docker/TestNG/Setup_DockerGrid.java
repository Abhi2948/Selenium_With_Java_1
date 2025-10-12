package docker.TestNG;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Setup_DockerGrid {
	public Process p;
	 
	@BeforeTest
//	@Test(priority=1)
	void startDockergrid() throws IOException, InterruptedException
	{
	p =  Runtime.getRuntime().exec("cmd /c start start_dockergrid.bat") ;           
	Thread.sleep(15000);
	}
		
	@AfterTest
//	@Test(priority=2)
	void stopDockergrid() throws IOException, InterruptedException
	{
	  Runtime.getRuntime().exec("cmd /c start stop_dockergrid.bat"); 
      Thread.sleep(5000);
      Runtime.getRuntime().exec("taskkill /f /im cmd.exe") ; //closes cmd's 
    }
}
/*package docker;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import java.lang.Process;

public class Setup_DockerGrid {

	public Process p;
	 
	@BeforeTest
	void startDockergrid() throws IOException, InterruptedException
	{
	p =  Runtime.getRuntime().exec("cmd /c start start_dockergrid.bat") ;           
	Thread.sleep(15000);
	}
		
	@AfterTest
	void stopDockergrid() throws IOException, InterruptedException
	{
	  Runtime.getRuntime().exec("cmd /c start stop_dockergrid.bat"); 
      Thread.sleep(5000);
      Runtime.getRuntime().exec("taskkill /f /im cmd.exe") ; //closes cmd's 
    }
}
*/
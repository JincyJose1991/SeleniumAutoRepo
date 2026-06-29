package step_definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class LoginSteps {
	//public  void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
		
		@Given("browser is open")
		public void browser_is_open() {
		   driver = new ChromeDriver();
		   driver.manage().window().maximize();
		   System.out.println("Browser is open");
		   driver.get("https://demo.guru99.com/test/newtours/index.php");
		
		}
		
		@When("user enters username {string} and password {string}")
		public void user_enters_username_and_password(String username, String password) throws InterruptedException {
		    driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(username);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		    Thread.sleep(2000);
		}
		
		@Then("user clicks on submit")
		public void user_clicks_on_submit() {
		    // Write code here that turns the phrase above into concrete actions
		   // throw new io.cucumber.java.PendingException();
			driver.findElement(By.xpath("//input[@name='submit']")).click();
		}

		@Then("user nagivagted to home page")
		public void user_nagivagted_to_home_page() {
			driver.findElement(By.xpath("//a[text()='Home']")).click();
		   
		}

		
		
		

	}


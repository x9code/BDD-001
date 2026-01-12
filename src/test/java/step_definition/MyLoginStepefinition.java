package step_definition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class MyLoginStepefinition {
	public WebDriver driver = null;
	
	
	@Given("open browser")
	public void open_browser() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@When("Enter the url {string}")
	public void enter_the_url(String url) {
	    driver.get("http://practice.automationtesting.in/");
	}



	@When("Click on My Account Menu")
	public void click_on_my_account_menu() {
	   driver.findElement(By.linkText("My Account")).click();
	}

	@When("Enter registered username and password")
	public void enter_registered_username_and_password() {
	    driver.findElement(By.id("username")).sendKeys("luffy67e@gmail.com");
	    driver.findElement(By.id("password")).sendKeys("hispeed009");
	}

	@When("Click on login button")
	public void click_on_login_button() {
	    driver.findElement(By.name("login")).click();
	}

	@Then("user must successfully login to the web page")
	public void user_must_successfully_login_to_the_web_page() {
	    String username = driver.findElement(By.xpath("//strong[text()='luffy67e']")).getText();
	    String expected = "luffy67e";
	    Assert.assertEquals(username, expected);
	    driver.quit();
	}

}

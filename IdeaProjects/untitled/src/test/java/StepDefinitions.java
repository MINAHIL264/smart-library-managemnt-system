import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class StepDefinitions {
    @Given("system is ready")
    public void system_ready() {
        System.out.println(">> Java System is Ready");
    }

    @When("action is executed")
    public void action_executed() {
        System.out.println(">> Java Action Executed");
    }

    @Then("output should be correct")
    public void output_correct() {
        System.out.println(">> Java Test Passed Successfully!");
    }
}
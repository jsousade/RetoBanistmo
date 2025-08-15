package org.example.title.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import org.example.title.questions.ValidatePrice;
import org.example.title.tasks.AddCourse;
import org.example.title.tasks.DeleteACourse;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.example.title.utils.Constants.URL;
import static org.hamcrest.Matchers.is;

public class ShoppingCart {
    private int price;

    @Given("Open the browser")
    public void openTheBrowser() {
        theActorInTheSpotlight().wasAbleTo(
                Open.url(URL)
        );
    }

    @When("add two course from the cart")
    public void addTwoCourseFromTheCart() {
        theActorInTheSpotlight().attemptsTo(
                AddCourse.toCart()
        );
    }

    @And("delete a course from the cart")
    public void deleteACourseFromTheCart() {
        theActorInTheSpotlight().attemptsTo(
                DeleteACourse.fromBasket()
        );
    }

    @Then("validate price is less than {int}")
    public void validatePriceIsLessThan(int price) {
        this.price = price;
        theActorInTheSpotlight().should(seeThat(ValidatePrice.isLessThat(price),is(true)));
    }
}

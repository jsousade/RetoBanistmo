package org.example.title.runners;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/shopping_cart.feature",
        glue = "org.example.title.stepdefinitions",
        tags = "@successful",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)

public class ShoppingCartRunner {
}

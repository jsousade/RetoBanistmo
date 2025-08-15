package org.example.title.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.example.title.userinterfaces.BasketPage.BTN_REMOVE_COURSE;
import static org.example.title.userinterfaces.BasketPage.TXT_TOTAL_PRICES;

public class DeleteACourse implements Task {
    public static DeleteACourse fromBasket() {
        return Tasks.instrumented(DeleteACourse.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BTN_REMOVE_COURSE, isVisible()).forNoMoreThan(6).seconds(),
                Click.on(BTN_REMOVE_COURSE),
                Scroll.to(TXT_TOTAL_PRICES)
        );
    }
}

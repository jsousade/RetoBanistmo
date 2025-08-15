package org.example.title.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.*;
import static org.example.title.userinterfaces.ShopPage.*;

public class AddCourse implements Task {
    public static AddCourse toCart() {
        return Tasks.instrumented(AddCourse.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(TXT_TITLE_COURSE_JS),
                WaitUntil.the(TXT_CURSO_JS, isVisible()).forNoMoreThan(6).seconds(),
                WaitUntil.the(TXT_CURSO_JS, isEnabled()).forNoMoreThan(6).seconds(),
                Click.on(TXT_CURSO_JS),
                Click.on(TXT_CURSO_HTML),
                Scroll.to(TXT_CURSO_JS),
                WaitUntil.the(TXT_SHOPPING_CART, isVisible()).forNoMoreThan(6).seconds(),
                Click.on(TXT_SHOPPING_CART)
        );
    }
}

package org.example.title.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.TextContent;

import static org.example.title.userinterfaces.BasketPage.TXT_TOTAL;
import static org.example.title.userinterfaces.BasketPage.TXT_TOTAL_PRICES;

public class ValidatePrice implements Question<Boolean> {
    public final int priceCourse;

    public ValidatePrice(int priceCourse) {
        this.priceCourse = priceCourse;
    }

    public static ValidatePrice isLessThat(int priceCourse) {
        return new ValidatePrice(priceCourse);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String Dato = actor.asksFor(Text.of(TXT_TOTAL));
        String textoLimpio = Dato.replaceAll("₹", "");
        Double DatoToInteger = Double.parseDouble(textoLimpio);
        System.out.println("Dato del total "+ DatoToInteger);
        System.out.println("Dato a comparar "+ priceCourse);
        boolean result;
        if(DatoToInteger < priceCourse){
            result = true;
        } else
        {
            result = false;
        }
        return result;
    }
}

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public enum WeekDay {
    MONDAY("ДУЙШӨМБҮ"),
    TUESDAY("ШЕЙШЕМБИ"),
    WEDNESDAY("ШАРШЕМБИ"),
    THURSDAY("БЕЙШЕМБИ"),
    FRIDAY(" ЖУМА"),
    SATURDAY("ИШЕМБИ"),
    SUNDAY("ЖЕКШЕМБИ");

    private String translator;

    WeekDay(String translator) {
        this.translator = translator;
    }

    public void setTranslator(String translator) {
        this.translator = translator;
    }

    @Override
    public String toString() {
        return "WeekDay{" +
                "translator='" + translator + '\'' +
                "} " + super.toString();
    }
}

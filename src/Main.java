import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Күндү тандаңыз:");
        System.out.println("ДУЙШӨМБҮ, ШЕЙШЕМБИ, ШАРШЕМБИ, БЕЙШЕМБИ, ЖУМА, ИШЕМБИ, ЖЕКШЕМБИ");

        WeekDay day = WeekDay.valueOf(sc.nextLine().toUpperCase());

        switch (day) {
            case MONDAY:
                System.out.println("Дүйшөмбү күнү Java окуйм");
                break;
            case TUESDAY:
                System.out.println("Шейшемби күнү англис тили сабагын окуйм");
                break;
            case WEDNESDAY:
                System.out.println("Шаршемби күнү математика окуйм");
                break;
            case THURSDAY:
                System.out.println("Бейшемби күнү практика кылам");
                break;
            case FRIDAY:
                System.out.println("Жума күнү кайталоо жасайм");
                break;
            case SATURDAY:
                System.out.println("Ишемби күнү эс алам");
                break;
            case SUNDAY:
                System.out.println("Жекшемби күнү үй-бүлө менен болом");
                break;
        }
    }
}

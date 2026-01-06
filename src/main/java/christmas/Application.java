package christmas;

import christmas.domain.EventPlanner;
import christmas.domain.MenuCatalog;
import christmas.domain.MenuOrder;
import christmas.view.InputView;
import christmas.view.OutputView;
import java.text.NumberFormat;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView iv = new InputView();
        OutputView ov = new OutputView();

//        System.out.println(iv.readDate());
//        System.out.println(iv.readMenuAndCount());

        ov.printStartGuide();
        ov.printBadge("");


        System.out.println(MenuCatalog.MAIN);
        MenuOrder order = new MenuOrder(List.of("제로콜라-2","레드와인-1", "타파스-17"));
        System.out.println(order);

        int count = 0;
        int beforeDiscount = order.calcAmount();

        if(beforeDiscount >= 120000) {
            count = 1;
        }

        ov.printPresent(0);

        ov.printOriginPrice(numberFormat(beforeDiscount));

        EventPlanner eventPlanner = new EventPlanner();

        int ddayDiscount = eventPlanner.calculateDDayDiscountPrice(3);
        boolean isWeekend = eventPlanner.isWeekend(3);
        int dayDiscount = eventPlanner.calculateWeekdaysDiscountPrice(2);
        if(isWeekend) {
            dayDiscount = eventPlanner.calculateWeekendDiscountPrice(1);
        }
        int specialDiscount = 0;
        int presentDiscount = 0;

        if(eventPlanner.isSpecialDay(3)){
            specialDiscount = 1000;
        }

        if(beforeDiscount > 120000) {
            presentDiscount = 25000;
        }

        ov.printEventRecord(
                List.of(
                        numberFormat(ddayDiscount),
                        numberFormat(dayDiscount),
                        numberFormat(specialDiscount),
                        numberFormat(presentDiscount)
                ), isWeekend);
        int eventPrice = eventPlanner.calculateEventPrice(3, 1, 2);
        int expectedPrice = beforeDiscount - eventPrice;

        ov.printEventPrice(numberFormat(eventPrice));

        ov.printExpectedPrice(numberFormat(expectedPrice));
    }

    private static String numberFormat(int number) {
        return NumberFormat.getInstance().format(number);
    }
}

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

//        int date = iv.readDate());
//        List<String> orders = iv.readMenuAndCount();

        ov.printStartGuide();

        MenuOrder order = new MenuOrder(List.of("제로콜라-2","레드와인-1", "아이스크림-17"));
        System.out.println(order);

        int count = 0;
        int dessertCount = order.countDessert();
        int mainCount = order.countMain();
        int beforeDiscount = order.calcAmount();

        if(beforeDiscount >= 120000) {
            count = 1;
        }

        ov.printPresent(count);

        ov.printOriginPrice(numberFormat(beforeDiscount));

        EventPlanner eventPlanner = new EventPlanner(beforeDiscount);

        int ddayDiscount = eventPlanner.calculateDDayDiscountPrice(3);
        boolean isWeekend = eventPlanner.isWeekend(3);
        int dayDiscount = eventPlanner.calculateWeekdaysDiscountPrice(dessertCount);
        if(isWeekend) {
            dayDiscount = eventPlanner.calculateWeekendDiscountPrice(mainCount);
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
        int eventPrice = eventPlanner.calculateEventPrice(3, mainCount, dessertCount);
        int expectedPrice = beforeDiscount - eventPrice;

        ov.printEventPrice(numberFormat(eventPrice));

        ov.printExpectedPrice(numberFormat(expectedPrice));
        ov.printBadge("");
    }

    private static String numberFormat(int number) {
        return NumberFormat.getInstance().format(number);
    }
}

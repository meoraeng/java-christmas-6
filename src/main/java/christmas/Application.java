package christmas;

import christmas.domain.Badges;
import christmas.domain.EventPlanner;
import christmas.domain.MenuOrder;
import christmas.view.InputView;
import christmas.view.OutputView;
import java.text.NumberFormat;
import java.util.List;
import java.util.function.Supplier;

public class Application {
    public static void main(String[] args) {
        InputView iv = new InputView();
        OutputView ov = new OutputView();

        ov.printStartGuide();

        int date = retryUntilValid(iv::readDate);
        MenuOrder order = retryUntilValid(() -> {
            List<String> orders = iv.readMenuAndCount();
            return new MenuOrder(orders);
        });

        ov.printExpectedBenefit(date);

        ov.printMenu(order);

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

        int ddayDiscount = eventPlanner.calculateDDayDiscountPrice(date);
        boolean isWeekend = eventPlanner.isWeekend(date);
        int dayDiscount = eventPlanner.calculateWeekdaysDiscountPrice(dessertCount);
        if(isWeekend) {
            dayDiscount = eventPlanner.calculateWeekendDiscountPrice(mainCount);
        }
        int specialDiscount = 0;
        int presentDiscount = 0;

        if(eventPlanner.isSpecialDay(date)){
            specialDiscount = 1000;
        }

        if(beforeDiscount > 120000) {
            presentDiscount = 25000;
        }
        List<Integer> prices = List.of(
                ddayDiscount,
                dayDiscount,
                specialDiscount,
                presentDiscount
        );

        int eventPrice = eventPlanner.calculateEventPrice(date, mainCount, dessertCount);
        int expectedPrice = beforeDiscount - eventPrice;
        List<String> formattedPrices = List.of();

        if(eventPrice != 0) {
            formattedPrices = prices.stream()
                    .map(Application::numberFormat)
                    .toList();
        }

        ov.printEventRecord(formattedPrices, isWeekend);

        ov.printEventPrice(numberFormat(eventPrice));

        ov.printExpectedPrice(numberFormat(expectedPrice));

        Badges badge = Badges.of(beforeDiscount);
        String badgeName = badge.getName();
        ov.printBadge(badgeName);
    }

    private static String numberFormat(int number) {
        return NumberFormat.getInstance().format(number);
    }

    private static <T> T retryUntilValid(Supplier<T> step) {
        while (true) {
            try {
                return step.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

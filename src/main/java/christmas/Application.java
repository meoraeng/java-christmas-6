package christmas;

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
        ov.printPresent(0);

        System.out.println(MenuCatalog.MAIN);
        MenuOrder order = new MenuOrder(List.of("제로콜라-2","레드와인-1", "타파스-1"));

        ov.printOriginPrice(numberFormat(order.calcAmount()));
    }

    private static String numberFormat(int number) {
        return NumberFormat.getInstance().format(number);
    }
}

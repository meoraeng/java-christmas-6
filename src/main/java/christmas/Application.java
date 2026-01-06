package christmas;

import christmas.domain.MenuCatalog;
import christmas.view.InputView;
import christmas.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView iv = new InputView();
        OutputView ov = new OutputView();

//        System.out.println(iv.readDate());
//        System.out.println(iv.readMenuAndCount());

        ov.printStartGuide();
        ov.printBadge("");
        ov.printPresent(0);

        System.out.println(MenuCatalog.DRINK);
    }
}

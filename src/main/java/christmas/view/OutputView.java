package christmas.view;

import java.util.List;

public class OutputView {
    private final String START_GUIDE_TEXT = "안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.";
    private final String EXPECTED_BENEFIT_GUIDE = "12월 %d일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!";

    public void printStartGuide() {
        System.out.println(START_GUIDE_TEXT);
    }

    public void printExpectedBenefit(int date) {
        printlnFormattedString(EXPECTED_BENEFIT_GUIDE, date);
    }

    public void printMenu(Object orders) {
        System.out.println("<주문 메뉴>");
        System.out.println(orders);
    }
    public void printOriginPrice(String price) {
        System.out.println("<할인 전 총주문 금액>");
        printlnFormattedString("%s원", price);
    }
    public void printPresent(int count) {
        System.out.println("<증정 메뉴>");
        if(count < 1) {
            System.out.println("없음");
            return;
        }
        printlnFormattedString("샴페인 %d개", count);
    }
    public void printEventRecord(List<String> prices, boolean isWeekend) {
        System.out.println("<혜택 내역>");

        if(prices.isEmpty()){
            System.out.println("없음");
            return;
        }

        System.out.println("크리스마스 디데이 할인: -" + prices.get(0) + "원");
        if(isWeekend){
            System.out.println("주말 할인: -" + prices.get(1) + "원");
        }
        if(!isWeekend){
            System.out.println("평일 할인: -" + prices.get(1) + "원");
        }
        System.out.println("특별 할인: -" + prices.get(2) + "원");
        System.out.println("증정 이벤트: -" + prices.get(3) + "원");
    }

    public void printEventPrice(String price) {
        System.out.println("<총혜택 금액>");
        printlnFormattedString("-%s원", price);
    }

    public void printExpectedPrice(String price) {
        System.out.println("<할인 후 예상 결제 금액>");
        printlnFormattedString("%s원", price);
    }
    public void printBadge(String str) {
        System.out.println("<12월 이벤트 배지>");
        if (str.isEmpty()) {
            System.out.println("없음");
            return;
        }
        System.out.println(str);
    }


    private void printlnFormattedString(String message, Object... args) {
        String result = String.format(message, args);
        System.out.println(result);
    }
}

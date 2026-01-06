package christmas.view;

public class OutputView {
    private final String START_GUIDE_TEXT = "안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.";
    private final String EXPECTED_BENEFIT_GUIDE = "12월 %d일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!";

    public void printStartGuide() {
        System.out.println(START_GUIDE_TEXT);
    }

    public void printExpectedBenefit(int date) {
        printlnFormattedString(EXPECTED_BENEFIT_GUIDE, date);
    }

    public void printMenu() {
        System.out.println("<주문 메뉴>");
        // List로 받아와서 리스트 만큼 출력하도록 하고 format된 스트링 제공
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
        printlnFormattedString("샴페인 %d", count);
    }
    public void printEventRecord() {
        System.out.println("<혜택 내역>");
        // 리스트가 빈 경우 없음 출력
        // 리스트 형태로 받아와서 출력
    }
    public void printEventPrice(String price) {
        System.out.println("<총혜택 금액>");
        printlnFormattedString("-%d", price);
    }
    public void printExpectedPrice(String price) {
        System.out.println("<할인 후 예상 결제 금액>");
        printlnFormattedString("%d", price);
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

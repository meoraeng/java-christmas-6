package christmas.view;

import camp.nextstep.edu.missionutils.Console;
import christmas.constants.ErrorMessage;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private final String READ_DATE_TEXT = "12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)";
    private final String READ_MENU_AND_COUNT_TEXT = "주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)";

    public int readDate() {
        System.out.println(READ_DATE_TEXT);

        String stringInput = Console.readLine();
        validateEmptyInput(stringInput);

        try {
            int intInput = Integer.parseInt(stringInput);
            validateDate(intInput);

            return intInput;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DATE_ERROR.getMessage());
        }
    }

    public List<String> readMenuAndCount() {
        System.out.println(READ_MENU_AND_COUNT_TEXT);
        String input = Console.readLine();
        validateEmptyInput(input);

        return splitStringByComma(input);
    }

    private List<String> splitStringByComma(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim) // split된 항목 앞 뒤 공백 제거
                .filter(s -> !s.isEmpty()) // 콤마가 두번 겹치는 경우 필터링
                .collect(Collectors.toList());
    }

    private void validateEmptyInput(String input) {
        if(input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.BLANK_INPUT_ERROR.getMessage());
        }
    }

    private void validateDate(int date) {
        if (date > 31 || date < 1) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DATE_ERROR.getMessage());
        }
    }
}

package code;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class LoginUtils {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+994[0-9]{9}$");
    private static final Pattern CARD_PATTERN = Pattern.compile("^[0-9]{16}$");

    private static final int PASSWORD_MIN_LENGTH = 8;
    private static final int PASSWORD_MAX_LENGTH = 16;

    private LoginUtils() {
    }


    public static boolean validatePhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }


    public static List<String> validatePassword(String password) {
        List<String> errors = new ArrayList<>();
        if (password == null) {
            errors.add("şifrə boşdur");
            return errors;
        }

        int length = password.codePointCount(0, password.length());
        if (length < PASSWORD_MIN_LENGTH) {
            errors.add("çox qısadır (minimum " + PASSWORD_MIN_LENGTH + " simvol)");
        } else if (length > PASSWORD_MAX_LENGTH) {
            errors.add("çox uzundur (maksimum " + PASSWORD_MAX_LENGTH + " simvol)");
        }
        if (password.codePoints().noneMatch(Character::isUpperCase)) {
            errors.add("böyük hərf yoxdur");
        }
        if (password.chars().noneMatch(c -> c >= '0' && c <= '9')) {
            errors.add("rəqəm yoxdur");
        }
        return errors;
    }


    public static String maskCard(String cardNumber) {
        if (cardNumber == null || !CARD_PATTERN.matcher(cardNumber).matches()) {
            throw new IllegalArgumentException("kart nömrəsi 16 rəqəmdən ibarət olmalıdır");
        }
        return cardNumber.substring(0, 6) + "*".repeat(6) + cardNumber.substring(12);
    }
}
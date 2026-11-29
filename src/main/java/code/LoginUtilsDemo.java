package code;

import java.util.List;

public class LoginUtilsDemo {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== validate_phone ===");
        checkPhone("+994501234567", true);    // düzgün
        checkPhone("+994701234567", true);    // düzgün, başqa operator
        checkPhone("+99450123456", false);    // 8 rəqəm
        checkPhone("+9945012345678", false);  // 10 rəqəm
        checkPhone("994501234567", false);    // "+" yoxdur
        checkPhone("+995501234567", false);   // səhv ölkə kodu
        checkPhone("+99450123456a", false);   // hərf var
        checkPhone("+994 50 123 45 67", false); // boşluqlar
        checkPhone("", false);                // boş
        checkPhone(null, false);              // null

        System.out.println();
        System.out.println("=== validate_password ===");
        checkPassword("Parol123", List.of());                     // düzgün, min sərhəd (8)
        checkPassword("Abcdefghijklmn12", List.of());             // düzgün, max sərhəd (16)
        checkPassword("Pa1", List.of("çox qısadır (minimum 8 simvol)"));
        checkPassword("Abcdefghijklmno12", List.of("çox uzundur (maksimum 16 simvol)")); // 17
        checkPassword("parol123", List.of("böyük hərf yoxdur"));
        checkPassword("Parolsuz", List.of("rəqəm yoxdur"));
        checkPassword("abc", List.of(
                "çox qısadır (minimum 8 simvol)", "böyük hərf yoxdur", "rəqəm yoxdur"));
        checkPassword("", List.of(
                "çox qısadır (minimum 8 simvol)", "böyük hərf yoxdur", "rəqəm yoxdur"));
        checkPassword(null, List.of("şifrə boşdur"));

        System.out.println();
        System.out.println("=== mask_card ===");
        checkMask("4169738812345678", "416973******5678");
        checkMask("1234567890123456", "123456******3456");
        checkMask("416973881234567", null);       // 15 rəqəm -> xəta
        checkMask("41697388123456789", null);     // 17 rəqəm -> xəta
        checkMask("4169 7388 1234 5678", null);   // boşluqlar -> xəta
        checkMask("41697388abcd5678", null);      // hərf -> xəta
        checkMask("", null);                      // boş -> xəta
        checkMask(null, null);                    // null -> xəta

        System.out.println();
        System.out.printf("Nəticə: %d PASS, %d FAIL%n", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void checkPhone(String input, boolean expected) {
        boolean actual = LoginUtils.validatePhone(input);
        report(input, String.valueOf(actual), String.valueOf(expected), actual == expected);
    }

    private static void checkPassword(String input, List<String> expected) {
        List<String> actual = LoginUtils.validatePassword(input);
        report(input, actual.toString(), expected.toString(), actual.equals(expected));
    }

    /** expected == null olduqda xəta (IllegalArgumentException) gözlənilir. */
    private static void checkMask(String input, String expected) {
        String actual;
        try {
            actual = LoginUtils.maskCard(input);
        } catch (IllegalArgumentException e) {
            actual = "XƏTA: " + e.getMessage();
        }
        boolean ok = expected == null ? actual.startsWith("XƏTA") : actual.equals(expected);
        report(input, actual, expected == null ? "XƏTA" : expected, ok);
    }

    private static void report(String input, String actual, String expected, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        String shown = input == null ? "null" : "\"" + input + "\"";
        System.out.printf("[%s] giriş: %-22s -> nəticə: %s%s%n",
                ok ? "PASS" : "FAIL", shown, actual,
                ok ? "" : "  (gözlənilən: " + expected + ")");
    }
}

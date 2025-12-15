package com.klu.spv.policy;

import java.util.regex.Pattern;

public class PasswordPolicy {

    // Default password rules (as per project requirement)
    private static final int MIN_LENGTH = 8;
    private static final boolean REQUIRE_UPPERCASE = true;
    private static final boolean REQUIRE_DIGIT = true;
    private static final boolean REQUIRE_SYMBOL = true;

    // Build regex dynamically based on policy
    private static String buildRegex() {
        StringBuilder regex = new StringBuilder("^");

        if (REQUIRE_UPPERCASE) regex.append("(?=.*[A-Z])");
        if (REQUIRE_DIGIT) regex.append("(?=.*[0-9])");
        if (REQUIRE_SYMBOL) regex.append("(?=.*[@#$%^&+=!])");

        regex.append(".{" + MIN_LENGTH + ",}$");

        return regex.toString();
    }

    private static final Pattern POLICY_PATTERN = Pattern.compile(buildRegex());

    // Validate password strength
    public static boolean isStrong(String password) {
        return POLICY_PATTERN.matcher(password).matches();
    }
}
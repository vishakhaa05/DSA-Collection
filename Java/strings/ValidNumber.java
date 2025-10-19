public class ValidNumber {

    public boolean isNumber(String s) {
        s = s.trim(); // remove leading/trailing spaces
        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenExp = false;
        boolean digitAfterExp = true; // default true, becomes false if 'e' is found

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Case 1: Digit
            if (Character.isDigit(c)) {
                seenDigit = true;
                if (seenExp) digitAfterExp = true; // digit after exponent is valid
            }
            // Case 2: Sign (+ or -)
            else if (c == '+' || c == '-') {
                // valid only at start OR just after exponent
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            }
            // Case 3: Dot (.)
            else if (c == '.') {
                // Dot is invalid if we've seen a dot already OR if exponent already appeared
                if (seenDot || seenExp) return false;
                seenDot = true;
            }
            // Case 4: Exponent (e/E)
            else if (c == 'e' || c == 'E') {
                // Exponent invalid if we already saw one OR no digit before exponent
                if (seenExp || !seenDigit) return false;
                seenExp = true;
                digitAfterExp = false; // must check digits after this
            }
            // Case 5: Invalid characters
            else {
                return false;
            }
        }

        // Must have at least one digit overall, and if exponent exists, digits after it
        return seenDigit && digitAfterExp;
    }

    // Example test
    public static void main(String[] args) {
        ValidNumber checker = new ValidNumber();

        System.out.println(checker.isNumber("0"));        // true
        System.out.println(checker.isNumber("e"));        // false
        System.out.println(checker.isNumber("."));        // false
        System.out.println(checker.isNumber("2e10"));     // true
        System.out.println(checker.isNumber("-90E3"));    // true
        System.out.println(checker.isNumber("95a54e53")); // false
    }
}

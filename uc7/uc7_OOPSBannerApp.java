/**
 * UC7 - Store Character Pattern in a Class
 * Demonstrates Inner Static Class and OOPS principles
 */
public class uc7_OOPSBannerApp {

    /**
     * Inner Static Class to encapsulate character and its pattern
     */
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        /**
         * Constructor to initialize character and pattern
         * @param character character value
         * @param pattern 7-line banner pattern
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter for character
         * @return character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter for pattern
         * @return pattern array
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    // Utility method for O pattern
    public static String[] getOPattern() {
        return new String[] {
                " ******** ",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                " ******** "
        };
    }

    // Utility method for P pattern
    public static String[] getPPattern() {
        return new String[] {
                " ******** ",
                "*        *",
                "*        *",
                "******** ",
                "*        ",
                "*        ",
                "*        "
        };
    }

    // Utility method for S pattern
    public static String[] getSPattern() {
        return new String[] {
                " ******** ",
                "*        ",
                "*        ",
                " ******** ",
                "        *",
                "        *",
                " ******** "
        };
    }

    public static void main(String[] args) {

        // Create array of CharacterPatternMap objects
        CharacterPatternMap[] patterns = {
                new CharacterPatternMap('O', getOPattern()),
                new CharacterPatternMap('P', getPPattern()),
                new CharacterPatternMap('S', getSPattern())
        };

        // Build banner using StringBuilder
        for (int row = 0; row < 7; row++) {

            StringBuilder lineBuilder = new StringBuilder();

            // O
            lineBuilder.append(patterns[0].getPattern()[row]).append(" ");

            // O
            lineBuilder.append(patterns[0].getPattern()[row]).append(" ");

            // P
            lineBuilder.append(patterns[1].getPattern()[row]).append(" ");

            // S
            lineBuilder.append(patterns[2].getPattern()[row]);

            System.out.println(lineBuilder.toString());
        }
    }
}

public class uc6_OOPSBannerApp {

    public static void main(String[] args) {

        // Get patterns for each letter
        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        // Build banner using helper methods
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join(" ",
                    oPattern[i], " ",
                    oPattern[i], " ",
                    pPattern[i], " ",
                    sPattern[i]);
        }

        // Print using enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }

    // Helper method for O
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

    // Helper method for P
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

    // Helper method for S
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
}

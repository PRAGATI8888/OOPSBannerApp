public class uc5_OOPSBannerApp {

    public static void main(String[] args) {

        // Inline array declaration and initialization
        String[] banner = {

                String.join(" ",
                        " ******** ", " ", " ******** ", " ",
                        " ******** ", " ", " ******** "),

                String.join(" ",
                        "*        *", " ", "*        *", " ",
                        "*        *", " ", "*        "),

                String.join(" ",
                        "*        *", " ", "*        *", " ",
                        "*        *", " ", "*        "),

                String.join(" ",
                        "*        *", " ", "*        *", " ",
                        "******** ", " ", "******** "),

                String.join(" ",
                        "*        *", " ", "*        *", " ",
                        "*        ", " ", "       * "),

                String.join(" ",
                        "*        *", " ", "*        *", " ",
                        "*        ", " ", "       * "),

                String.join(" ",
                        " ******** ", " ", " ******** ", " ",
                        "*         ", " ", "******** ")
        };

        // Enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}

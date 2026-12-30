public class AccessChecker {
    public static void main(String[] args) {
        int code = 5;

        String view = "No";
        String edit = "No";
        String delete = "No";

        if ((code & 1) != 0) {
            view = "Yes";
        }

        if ((code & 2) != 0) {
            edit = "Yes";
        }

        if ((code & 4) != 0) {
            delete = "Yes";
        }

        System.out.println("Code " + code + " -> View: " + view +
                " | Edit: " + edit +
                " | Delete: " + delete);
    }
}
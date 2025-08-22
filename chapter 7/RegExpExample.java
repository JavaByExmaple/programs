
public class RegExpExample {

    public static boolean isValidEmail(String email) {
        String regExp = ".+@.+\\..+";
        return email.matches(regExp);
    }

    public static boolean isValidEmail0(String email) {
        if (email.indexOf('@') == -1) {
            return false;
        }
        String name = email.substring(0, email.indexOf('@'));
        String domain = email.substring(email.indexOf('@') + 1, email.length());
        if (name.length() < 2) {
            return false;
        }
        if (domain.length() < 5) {
            return false;
        }
        if (domain.indexOf('.') == -1 || domain.indexOf('.') == 1 || domain.indexOf('.') == domain.length()) {
            return false;
        }
        String label = domain.substring(0, domain.indexOf('.'));
        String level = domain.substring(domain.indexOf('.') + 1, domain.length());
        if (label.length() < 2 || level.length() < 2) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] array = {"10L", "23L", "30L", "11L"};
        for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);
    }
   array.forEach(System.out::println);

        String email1 = "moussa.madihi@company.com";
        String email2 = "jawad@company.net";
        String email3 = "jawad.company.com";
        String email4 = "jawad@company.";
        System.out.println("<<" + email1 +  isValidEmail(email1));
        System.out.println("<<" + email2 + ">>: is a valid email? : " + isValidEmail(email2));
        System.out.println("<<" + email3 + ">>: is a valid email? : " + isValidEmail(email3));
        System.out.println("<<" + email4 + ">>: is a valid email? : " + isValidEmail(email4));
    }

    public static boolean isValidName(String fullName) {
        if (fullName.indexOf(' ') == -1) {
            return false;
        }
        String fName = fullName.substring(0, fullName.indexOf(' '));
        String lName = fullName.substring(fullName.indexOf('@') + 1, fullName.length());
        if (fName.length() < 1 || lName.length() < 1) {
            return false;
        }
        return true;
    }

}

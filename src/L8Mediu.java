import javax.xml.validation.Validator;

class Validator1 {

    //metoda mail valid
    public static boolean isEmailValid (String email)
    {
        if (email == null) return false;
        if (!email.contains("@")) return false;

        int atPos = email.indexOf("@");
        int dotPos = email.lastIndexOf(".");

        // "@" trebuie să fie înainte de "."
        return atPos > 0 && dotPos > atPos + 1 && dotPos < email.length() - 1;
    }

    public static boolean isPasswordStrong (String password)
    {
        if (password == null || password.length() < 8) return false;
        //return password.matches(".*\\d.*");
        return password.matches(".*[0-9].*") && password.matches(".*[A-Za-z].*");
    }

}

public class L8Mediu {
    static void main(String[] args) {
        System.out.println("Validare email");
        System.out.println("test@test.com  " + Validator1.isEmailValid("test@test.com"));
        System.out.println("test@test.con  " + Validator1.isEmailValid("test@test.com"));
        System.out.println("test.test.com  " + Validator1.isEmailValid("test@test.com"));
        System.out.println();
        System.out.println("Validare Password");
        System.out.println("12345dfki  " + Validator1.isPasswordStrong("12345dfki"));
        System.out.println("gfh  " + Validator1.isPasswordStrong("12345dfki"));
        System.out.println("kjhdjshiuh3249872iej  " + Validator1.isPasswordStrong("12345dfki"));
    }
}

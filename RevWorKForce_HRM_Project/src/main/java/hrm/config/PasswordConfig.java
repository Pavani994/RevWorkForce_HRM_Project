package hrm.config;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordConfig {

    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
    }

    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        if (plainPassword == null || hashedPassword == null) return false;
        // Only call BCrypt if stored value looks like a bcrypt hash (avoids "Bad salt length" when DB has plain text or bad hash)
        if (!hashedPassword.startsWith("$2a$") && !hashedPassword.startsWith("$2b$")) return false;
        if (hashedPassword.length() != 60) return false;
        try {
            return BCrypt.checkpw(plainPassword, hashedPassword);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(hashPassword("admin123"));
        System.out.println(hashPassword("manager123"));
        System.out.println(hashPassword("emp123"));
    }



}

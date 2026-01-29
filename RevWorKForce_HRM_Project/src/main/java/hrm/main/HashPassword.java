package hrm.main;

import hrm.config.PasswordConfig;
import hrm.config.LogConfig;
import org.slf4j.Logger;

public class HashPassword {

    private static final Logger logger = LogConfig.getLogger(HashPassword.class);

    public static void main(String[] args) {
        // Generate bcrypt hashes for default login passwords. Copy these into your SQL:

        String[] defaults = { "admin123", "manager123", "emp123" };
        for (int i = 0; i < defaults.length; i++) {
            String plain = defaults[i];
            String hash = PasswordConfig.hashPassword(plain);
            logger.info("emp_id {} ({}): {}", i + 1, plain, hash);
        }
    }
}

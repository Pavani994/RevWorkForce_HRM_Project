package hrm.main;

import hrm.config.PasswordConfig;
import hrm.config.LogConfig;
import org.slf4j.Logger;

public class HashPassword {

    private static final Logger logger = LogConfig.getLogger(HashPassword.class);

    public static void main(String[] args) {

        String plainPassword = "emp123"; // change this when needed
        String hashed = PasswordConfig.hashPassword(plainPassword);

        logger.info("Generated hashed password for provided input");
        logger.debug("Plain Password: {}", plainPassword);
        logger.info("Hashed Password: {}", hashed);
    }
}

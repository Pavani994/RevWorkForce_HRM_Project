package hrm.main;

import hrm.controller.MainController;
import hrm.config.LogConfig;
import org.slf4j.Logger;

public class MainApp {

    private static final Logger logger = LogConfig.getLogger(MainApp.class);

    public static void main(String[] args) {

        logger.info("HRM Application Started");

        try {
            new MainController().start();
        } catch (Exception e) {
            logger.error("Unexpected error while running HRM application", e);
        }

        logger.info("HRM Application Closed");
    }
}

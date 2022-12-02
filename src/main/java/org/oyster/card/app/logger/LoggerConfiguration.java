package org.oyster.card.app.logger;

import org.oyster.card.app.utils.Constants;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.logging.LogManager;
import java.util.logging.Level;

public class LoggerConfiguration {
    private static final LogManager logManager = LogManager.getLogManager();
    private static final Logger LOGGER = Logger.getLogger("LoggerFormatter");

    public static void config(){
        try {

            logManager.readConfiguration(new FileInputStream(Constants.LOGGER_PROPERTY_FILE_PATH));

        } catch (IOException exception) {

            LOGGER.log(Level.SEVERE, "Error in loading configuration",exception);
        }
    }
}

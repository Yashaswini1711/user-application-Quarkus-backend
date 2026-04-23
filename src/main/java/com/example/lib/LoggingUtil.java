package com.example.lib;

import org.jboss.logging.Logger;

public class LoggingUtil {

    private static final Logger LOG = Logger.getLogger(LoggingUtil.class);

    public static void log(String message, Object data) {
        LOG.info(message + " : " + data);
    }
}
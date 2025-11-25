package ua.util;

import java.util.logging.*;

public class LoggerUtil {

    public static void configureGlobalLogging() {
        Logger root = Logger.getLogger("");
        for (Handler h : root.getHandlers()) {
            root.removeHandler(h);
        }

        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);
        handler.setFormatter(new SimpleFormatter());

        root.addHandler(handler);
        root.setLevel(Level.ALL);
    }
}

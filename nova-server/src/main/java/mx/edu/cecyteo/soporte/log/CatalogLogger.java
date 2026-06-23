package mx.edu.cecyteo.soporte.log;

import mx.edu.cecyteo.soporte.shared.UserSession;
import org.apache.log4j.Logger;

public class CatalogLogger {
    public static void  getErrors(Logger log, String message, UserSession userSession, String method) {
        StringBuilder error = new StringBuilder();
        error.append("Method: ").append(method);
        error.append(". Error: ").append(message);
        error.append(". User: ").append(userSession == null ? "null" : userSession.getUsername());
        log.error(error);
    }
}

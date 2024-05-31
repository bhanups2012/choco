/**
 * 
 */
package choco.service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/**
 * @author bkhushwaha
 *
 */
public class SessionHandler {

	private static Map<String, Map<String, String>> sessionHandler = new HashMap<>();
	private static Map<String, String> sessionAndExpireMap = new HashMap<String, String>(1);
	private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

	public static void addSession(String username, String sessionKey) {
		LocalDateTime sessionCreateTime = LocalDateTime.now();
		String sessionDateTime = sessionCreateTime.format(formatter);
		sessionAndExpireMap = new HashMap<String, String>(1);
		sessionAndExpireMap.put(sessionKey, sessionDateTime);
		sessionHandler.put(username, sessionAndExpireMap);
	}

	public static void removeSession(String sessionId) {
		sessionHandler.remove(sessionId);
	}

	public static boolean verifySession(String username) {
		Map<String, String> sessionDateTime = sessionHandler.get(username);
		if (sessionDateTime != null) {
			Iterator<Map.Entry<String, String>> userAndSessionMap = sessionDateTime.entrySet().iterator();
			LocalDateTime ldSessionDateTime = LocalDateTime.parse(userAndSessionMap.next().getValue(), formatter)
					.plusHours(12);
			LocalDateTime currentDateTime = LocalDateTime.now();
			if (currentDateTime.isBefore(ldSessionDateTime)) {
				return false;
			}
		}
		return true;

	}

	public static Map<String, Map<String, String>> getUserSessionHandler() {
		return sessionHandler;
	}

	public static String encode(String valueToEncode) {
		return Base64.getEncoder().encodeToString(valueToEncode.getBytes(StandardCharsets.UTF_8));
	}

	public static String generateSessionId() {
		String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();	
        while (salt.length() < 18) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        String saltKey = salt.toString();
		return Base64.getEncoder()
				.encodeToString(saltKey.getBytes(StandardCharsets.UTF_8));
	}

}

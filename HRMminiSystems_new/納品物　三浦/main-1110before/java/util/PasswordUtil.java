package util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PasswordUtil {
	 public static boolean verify(String inputPassword, String hashedPassword) {
		    try {
		      MessageDigest md = MessageDigest.getInstance("SHA-256");
		      byte[] hash = md.digest(inputPassword.getBytes(StandardCharsets.UTF_8));
		      String encoded = Base64.getEncoder().encodeToString(hash);
		      return encoded.equals(hashedPassword);
		    } catch (NoSuchAlgorithmException e) {
		      return false;
		    }
		  }
		}

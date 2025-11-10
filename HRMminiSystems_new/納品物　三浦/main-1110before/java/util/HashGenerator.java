package util;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

		public class HashGenerator {
			  public static void main(String[] args) {
			    String password = "password3"; // ← ここに好きなパスワードを入れる
			    try {
			      MessageDigest md = MessageDigest.getInstance("SHA-256");
			      byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
			      String hashedPassword = Base64.getEncoder().encodeToString(hash);
			      System.out.println("ハッシュ化されたパスワード: " + hashedPassword);
			    } catch (NoSuchAlgorithmException e) {
			      e.printStackTrace();
			    }
			  }
	}



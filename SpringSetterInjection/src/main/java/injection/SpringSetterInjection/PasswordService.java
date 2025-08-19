package injection.SpringSetterInjection;

import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

public class PasswordService {

	public String encodePassword(String password) {

		Encoder encode = Base64.getEncoder();

		return encode.encodeToString(password.getBytes());

	}

	public String decodePassword(String password) {

		Decoder decode = Base64.getDecoder();

		byte[] b= decode.decode(password);

		return new String(b);
	}
}

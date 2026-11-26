package ebank;

import java.util.Locale;
import java.util.Random;
import java.util.ResourceBundle;

/**
 *
 * @author admin
 */
public class Ebank {
   
    
    private ResourceBundle bundle;

    // Tap hop cac ky tu dung de sinh ma Captcha ngau nhien
    private static final String CAPTCHA_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public Ebank() {
    }

   
    public void setLocale(Locale locale) {
        this.bundle = ResourceBundle.getBundle("ebank." + locale.getLanguage(), locale);
    }

   
    public String getMessage(String key) {
        return bundle.getString(key);
    }

    
    public String checkAccountNumber(String accountNumber) {
        // Regex kiem tra: dung 10 chu so tu 0-9
        if (accountNumber == null || !accountNumber.matches("^\\d{10}$")) {
            return getMessage("errCheckInputAccount");
        }
        return "";
    }

   
    public String checkPassword(String password) {
        if (password == null || password.length() < 8 || password.length() > 31) {
            // Kiem tra do dai mat khau tu 8 den 31 ky tu
            return getMessage("errCheckLengthPassword");
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        // Duyet kiem tra mat khau co chua ca chu cai va chu so hay khong
        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                hasLetter = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            }
            if (hasLetter && hasDigit) {
                break;
            }
        }

        if (!hasLetter || !hasDigit) {
            return getMessage("errCheckAlphanumericPassword");
        }
        return "";
    }

  
    public String generateCaptcha() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        int length = 6;
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CAPTCHA_CHARS.length());
            sb.append(CAPTCHA_CHARS.charAt(index));
        }
        return sb.toString();
    }

   
    public String checkCaptcha(String captchaInput, String captchaGenerate) {
        if (captchaInput == null || captchaInput.isEmpty()) {
            return getMessage("errCaptchaIncorrect");
        }

        // Bat buoc nguoi dung phai nhap dung chinh xac toan bo ma captcha
        // Ket hop ham contains() theo de bai va kiem tra do dai chuoi
        if (!captchaGenerate.contains(captchaInput) || captchaInput.length() != captchaGenerate.length()) {
            return getMessage("errCaptchaIncorrect");
        }
        return "";
    }
    
    
}

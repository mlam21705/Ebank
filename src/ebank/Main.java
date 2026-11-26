package ebank;

import java.util.Locale;

/**
 *
 * @author admin
 */
public class Main {

    private static void login(Ebank ebank) {
        // 1. Nhap va kiem tra So tai khoan (Account Number)
        while (true) {
            System.out.print(ebank.getMessage("enterAccountNumber"));
            String acc = Validate.readInputString();
            String err = ebank.checkAccountNumber(acc);
            if (err.isEmpty()) {
                break;
            }
            // In thong bao loi tai khoan
            System.err.println(err);
        }

        // 2. Nhap va kiem tra Mat khau (Password)
        while (true) {
            System.out.print(ebank.getMessage("enterPassword"));
            String pwd = Validate.readInputString();
            String err = ebank.checkPassword(pwd);
            if (err.isEmpty()) {
                break;
            }
            // In thong bao loi mat khau
            System.err.println(err);
        }

        // 3. Sinh va kiem tra ma Captcha
        String captcha = ebank.generateCaptcha();
        System.out.println("Captcha: " + captcha);

        while (true) {
            System.out.print(ebank.getMessage("enterCaptcha"));
            String captchaInput = Validate.readInputString();
            String err = ebank.checkCaptcha(captchaInput, captcha);
            if (err.isEmpty()) {
                // Dang nhap thanh cong
                System.out.println(ebank.getMessage("loginSuccess"));
                break;
            }
            // In thong bao loi Captcha
            System.err.println(err);
        }
    }

    /**
     * Entry point of the Ebank Login program.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        Ebank ebank = new Ebank();

        while (true) {
            System.out.println("------- Login Program -------");
            System.out.println("1. Vietnamese");
            System.out.println("2. English");
            System.out.println("3. Exit");
            System.out.print("Please choice one option: ");
            int choice = Validate.checkInputIntLimit(1, 3);

            switch (choice) {
                case 1:
                    // Thiet lap ngon ngu Tieng Viet va tien hanh dang nhap
                    ebank.setLocale(new Locale("vi"));
                    login(ebank);
                    break;
                case 2:
                    // Thiet lap ngon ngu Tieng Anh va tien hanh dang nhap
                    ebank.setLocale(Locale.ENGLISH);
                    login(ebank);
                    break;
                case 3:
                    // Thoat chuong trinh
                    return;
            }
            System.out.println();
        }
    }

}

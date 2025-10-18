import java.util.Scanner;

public class App {
    private static int charToNum(char c) {
        return Character.toUpperCase(c) - 'A';
    }

    private static char numToChar(int n, boolean isLower) {
        return (char) (n + (isLower ? 'a' : 'A'));
    }

    private static boolean isNumeric(String key) {
        return key.matches("\\d+");
    }

    public static String encrypt(String plaintext, String key) {
        StringBuilder fullkey = new StringBuilder();
        if (isNumeric(key)) {
            int k = Integer.parseInt(key) % 26;
            fullkey.append((char) (k + 'A'));
        } else {
            fullkey.append(key.toLowerCase());
        }
        while (fullkey.length() < plaintext.replaceAll("[^a-zA-Z]", "").length()) {
            fullkey.append(plaintext.replaceAll("[^a-zA-Z]", "").charAt(fullkey.length() - (isNumeric(key) ? 1 : key.length())));
        }
        StringBuilder ciphertext = new StringBuilder();
        System.out.println("Encryption Table");
        System.out.printf("%-12s %-12s %-12s%n", "plain(p)", "key(k)", "cipher(c)");
        int indexkey = 0;
        for (int i = 0; i < plaintext.length(); i++) {
            char pt = plaintext.charAt(i);
            if (Character.isLetter(pt)) {
                boolean isLower = Character.isLowerCase(pt);
                int p = charToNum(pt);
                int k = charToNum(fullkey.charAt(indexkey));
                int c = (p + k) % 26;
                char cipherchar = numToChar(c, isLower);
                ciphertext.append(cipherchar);
                System.out.printf("%c(%-2d)         %c(%-2d)        %c(%-2d)%n", pt, p, fullkey.charAt(indexkey), k, cipherchar, c);
                indexkey++;
            } else {
                ciphertext.append(pt);
            }
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, String key) {
        StringBuilder fullkey = new StringBuilder();
        StringBuilder plaintext = new StringBuilder();
        if (isNumeric(key)) {
            int k = Integer.parseInt(key) % 26;
            fullkey.append((char) (k + 'A'));
        } else {
            fullkey.append(key.toUpperCase());
        }

        int indexkey = 0;
        System.out.println("Decryption Table");
        System.out.printf("%-12s %-12s %-12s%n", "Cipher(c)", "key(k)", "Plain(p)");
        for (int i = 0; i < ciphertext.length(); i++) {
            char ct = ciphertext.charAt(i);
            if (Character.isLetter(ct)) {
                boolean isLower = Character.isLowerCase(ct);
                int c = charToNum(ct);
                int k = charToNum(fullkey.charAt(indexkey));
                int p = (c - k + 26) % 26;
                char plainchar = numToChar(p, isLower);
                plaintext.append(plainchar);
                fullkey.append(Character.toUpperCase(plainchar));
                System.out.printf("%c(%-2d)         %c(%-2d)        %c(%-2d)%n", ct, c, fullkey.charAt(indexkey), k, plainchar, p);
                indexkey++;
            } else {
                plaintext.append(ct);
            }
        }
        return plaintext.toString();
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while (true) {
            String p;
            do {
                System.out.println("Enter a plaint text: ");
                p = sc.nextLine();
                if (isNumeric(p)) {
                    System.out.println("Invalid input. Plaintext cannot be purely numeric. Please try again.");
                }
            } while (isNumeric(p));
            
            System.out.println("Enter a key: ");
            String k = sc.nextLine();
            String e = encrypt(p, k);
            System.out.println("Encypt: "+e);
            System.out.println();
            String d = decrypt(e, k);
            System.out.println();
            System.out.println("Decrypt: "+d);

            System.out.println("Do you want to try again?(y / n): ");
            String ans = sc.nextLine();
            if (!ans.equalsIgnoreCase("y")) {
                System.out.println("Exiting..");
                break;
            }
        }
    }
}

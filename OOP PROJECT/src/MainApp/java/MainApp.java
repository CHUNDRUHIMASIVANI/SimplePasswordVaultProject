package MainApp.java;

import com.klu.spv.crypto.Cipher;
import com.klu.spv.crypto.XorCipher;
import com.klu.spv.exception.WeakPasswordException;
import com.klu.spv.factory.VaultFactory;
import com.klu.spv.io.AuditLogger;
import com.klu.spv.model.PasswordEntry;
import com.klu.spv.policy.PasswordPolicy;
import com.klu.spv.vault.Vault;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Choose encryption algorithm (Strategy Pattern)
        Cipher cipher = new XorCipher();

        // Salt key for XOR
        String saltKey = "MySaltKey123";

        // Create vault using Factory Pattern
        Vault vault = VaultFactory.getVault("file", cipher, saltKey);

        // Load existing vault.dat if exists
        vault.load();

        // CLI Menu loop
        while (true) {
            System.out.println("\n===== PASSWORD VAULT =====");
            System.out.println("1. Add Password");
            System.out.println("2. Retrieve Password");
            System.out.println("3. Delete Entry");
            System.out.println("4. Export All Logs");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addPassword(sc, vault, cipher, saltKey);
                    break;

                case "2":
                    retrievePassword(sc, vault, cipher, saltKey);
                    break;

                case "3":
                    deleteEntry(sc, vault);
                    break;

                case "4":
                    System.out.println("Exported log file: audit_log.txt");
                    break;

                case "5":
                    System.out.println("Exiting... Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ---------------------------- ADD PASSWORD ---------------------------------
    private static void addPassword(Scanner sc, Vault vault, Cipher cipher, String saltKey) {

        System.out.print("Enter Site Name: ");
        String site = sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String plainPassword = sc.nextLine();

        // Validate strong password before encrypting
        if (!PasswordPolicy.isStrong(plainPassword)) {
            System.out.println("❌ Weak Password! Must contain uppercase, digit, symbol & minimum 8 chars.");
            return;
        }

        // Encrypt password
        String encrypted = cipher.encrypt(plainPassword, saltKey);

        // Create entry
        PasswordEntry entry = new PasswordEntry(site, username, encrypted);

        vault.addEntry(entry);
		AuditLogger.log("ADD", site);
		System.out.println("✔ Password added successfully!");
    }

    // ---------------------------- RETRIEVE PASSWORD -----------------------------
    private static void retrievePassword(Scanner sc, Vault vault, Cipher cipher, String saltKey) {

        System.out.print("Enter Site Name: ");
        String site = sc.nextLine();

        PasswordEntry entry = vault.retrieve(site);

        if (entry == null) {
            System.out.println("❌ No entry found for site: " + site);
            return;
        }

        // Decrypt
        String decrypted = cipher.decrypt(entry.getEncryptedPassword(), saltKey);

        System.out.println("\n=== Retrieved Password ===");
        System.out.println("Site: " + site);
        System.out.println("Username: " + entry.getUsername());
        System.out.println("Password: " + decrypted);

        AuditLogger.log("RETRIEVE", site);
    }

    // ---------------------------- DELETE ENTRY ----------------------------------
    private static void deleteEntry(Scanner sc, Vault vault) {

        System.out.print("Enter Site to Delete: ");
        String site = sc.nextLine();

        vault.delete(site);
        AuditLogger.log("DELETE", site);

        System.out.println("✔ Entry deleted successfully!");
    }
}
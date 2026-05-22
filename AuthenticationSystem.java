package PBO11;

import java.io.*;
import java.util.Scanner;

public class AuthenticationSystem {

    static final String FILENAME = "users.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String pilihan;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Registrasi");
            System.out.println("2. Login");
            System.out.println("3. Tampilkan Seluruh Daftar Pengguna");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu [1-4]: ");
            pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    registrasi(scanner);
                    break;
                case "2":
                    login(scanner);
                    break;
                case "3":
                    tampilkanPengguna();
                    break;
                case "4":
                    System.out.println("Program selesai. Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Pilih 1-4.");
            }

        } while (!pilihan.equals("4"));

        scanner.close();
    }

    // ================= REGISTRASI =================
    static void registrasi(Scanner scanner) {

        System.out.println("\n=== MENU REGISTRASI ===");

        String username;
        String password;
        String role;

        // Validasi username
        while (true) {
            System.out.print("Masukkan username : ");
            username = scanner.nextLine().trim();

            if (username.isEmpty()) {
                System.out.println("Username tidak boleh kosong.");
            } else if (username.length() < 5) {
                System.out.println("Username minimal 5 karakter.");
            } else {
                break;
            }
        }

        // Validasi password
        while (true) {
            System.out.print("Masukkan password : ");
            password = scanner.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password tidak boleh kosong.");
            } else if (password.length() < 8) {
                System.out.println("Password minimal 8 karakter.");
            } else {
                break;
            }
        }

        // Validasi role
        while (true) {
            System.out.print("Masukkan role (admin/seller/buyer): ");
            role = scanner.nextLine().trim().toLowerCase();

            if (role.equals("admin") ||
                role.equals("seller") ||
                role.equals("buyer")) {
                break;
            } else {
                System.out.println(
                    "Role tidak valid. Hanya admin, seller, atau buyer yang diperbolehkan."
                );
            }
        }

        boolean userExists = false;
        File file = new File(FILENAME);

        if (file.exists()) {
            try {
                FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr);

                String line;

                while ((line = br.readLine()) != null) {

                    String[] parts = line.split(";");

                    if (parts.length >= 1) {

                        String registeredUser = parts[0];

                        if (registeredUser.equalsIgnoreCase(username)) {
                            userExists = true;
                            break;
                        }
                    }
                }

                br.close();
                fr.close();

            } catch (IOException e) {
                System.out.println("Terjadi kesalahan membaca file.");
            }
        }

        if (userExists) {
            System.out.println(
                "Registrasi gagal. Username sudah terdaftar. Gunakan lainnya."
            );
        } else {

            try {
                FileWriter fw = new FileWriter(FILENAME, true);

                fw.write(username + ";" + password + ";" + role + "\n");

                fw.close();

                System.out.println(
                    "Registrasi berhasil! Selamat, registrasi berhasil!"
                );

            } catch (IOException e) {
                System.out.println("Terjadi kesalahan menulis file.");
            }
        }
    }

    // ================= LOGIN =================
    static void login(Scanner scanner) {

        System.out.println("\n=== MENU LOGIN ===");

        System.out.print("Masukkan username : ");
        String username = scanner.nextLine().trim();

        System.out.print("Masukkan password : ");
        String password = scanner.nextLine().trim();

        File file = new File(FILENAME);

        if (!file.exists()) {
            System.out.println("Login gagal. Username atau password salah.");
            return;
        }

        boolean found = false;
        String role = "";

        try {

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");

                if (parts.length >= 3) {

                    String user = parts[0];
                    String pass = parts[1];
                    String userRole = parts[2];

                    if (user.equals(username) &&
                        pass.equals(password)) {

                        found = true;
                        role = userRole;
                        break;
                    }
                }
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan membaca file.");
        }

        if (found) {

            System.out.println("Login berhasil.");

            if (role.equalsIgnoreCase("admin")) {
                System.out.println(
                    "Selamat datang di dashboard Admin"
                );
            } else if (role.equalsIgnoreCase("seller")) {
                System.out.println(
                    "Selamat datang di dashboard Seller"
                );
            } else if (role.equalsIgnoreCase("buyer")) {
                System.out.println(
                    "Selamat datang di dashboard Buyer"
                );
            }

        } else {
            System.out.println(
                "Login gagal. Username atau password salah."
            );
        }
    }

    // ================= TAMPILKAN USER =================
    static void tampilkanPengguna() {

        File file = new File(FILENAME);

        if (!file.exists() || file.length() == 0) {
            System.out.println("Belum ada data pengguna.");
            return;
        }

        System.out.println("\n=== DAFTAR PENGGUNA TERDAFTAR ===");
        System.out.println("Username | Role");
        System.out.println("------------------------");

        try {

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");

                if (parts.length >= 3) {

                    System.out.println(
                        parts[0] + " | " + parts[2]
                    );
                }
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan membaca file.");
        }
    }
}
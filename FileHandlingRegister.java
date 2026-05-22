package PBO11;

import java.io.*;
import java.util.Scanner;

public class FileHandlingRegister {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String FILENAME = "users.txt";

        String username;
        String password;

        System.out.println("=== Menu Registrasi ===");

        // Validasi username
        while (true) {
            System.out.print("Masukkan username: ");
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
            System.out.print("Masukkan password: ");
            password = scanner.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password tidak boleh kosong.");
            } else if (password.length() < 8) {
                System.out.println("Password minimal 8 karakter.");
            } else {
                break;
            }
        }

        File file = new File(FILENAME);
        boolean userExists = false;

        FileReader fr = null;
        BufferedReader br = null;

        // Cek username sudah ada atau belum
        if (file.exists()) {
            try {
                fr = new FileReader(file);
                br = new BufferedReader(fr);

                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(";");

                    if (parts.length > 0) {
                        String registeredUser = parts[0];

                        if (registeredUser.equalsIgnoreCase(username)) {
                            userExists = true;
                            break;
                        }
                    }
                }

            } catch (IOException e) {
                System.out.println("Terjadi kesalahan saat membaca file.");
                e.printStackTrace();

            } finally {
                try {
                    if (br != null) br.close();
                    if (fr != null) fr.close();
                } catch (IOException e) {
                    System.out.println("Gagal menutup file reader.");
                }
            }
        }

        // Simpan data jika username belum ada
        if (userExists) {
            System.out.println("Username sudah terdaftar. Gunakan lainnya.");
        } else {
            FileWriter fw = null;

            try {
                fw = new FileWriter(FILENAME, true);
                fw.write(username + ";" + password + "\n");

                System.out.println("Registrasi berhasil. Data telah disimpan.");

            } catch (IOException e) {
                System.out.println("Terjadi kesalahan saat menulis file.");
                e.printStackTrace();

            } finally {
                try {
                    if (fw != null) fw.close();
                } catch (IOException e) {
                    System.out.println("Gagal menutup file writer.");
                }
            }
        }

        scanner.close();
    }
}
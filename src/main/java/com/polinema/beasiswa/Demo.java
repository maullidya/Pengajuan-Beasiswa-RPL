package com.polinema.beasiswa;

import java.util.Scanner;

/**
 * Kelas utama untuk mendemonstrasikan fitur FR-03 Cek Kelayakan Beasiswa.
 */
public class Demo {

  /**
   * Titik masuk utama program.
   */
  public static void main(String[] args) {
    KelayakanService service = new KelayakanService();

    try (Scanner scanner = new Scanner(System.in)) {
      System.out.println("=== CEK KELAYAKAN PENGAJUAN BEASISWA (FR-03) ===");

      System.out.print("Masukkan NIM          : ");
      String nim = scanner.nextLine();

      System.out.print("Masukkan ID Beasiswa  : ");
      String idBeasiswa = scanner.nextLine();

      System.out.print("Masukkan IPK (0-4)    : ");
      Double ipk = parseDoubleOrNull(scanner.nextLine());

      System.out.print("Masukkan Semester     : ");
      Integer semester = parseIntegerOrNull(scanner.nextLine());

      System.out.println("\n--- HASIL PENGECEKAN ---");
      HasilKelayakan hasil = service.cekKelayakan(nim, idBeasiswa, ipk, semester);
      tampilkanHasil(hasil);
    }
  }

  private static Double parseDoubleOrNull(String input) {
    if (input == null || input.isBlank()) {
      return null;
    }
    try {
      return Double.parseDouble(input.trim().replace(",", "."));
    } catch (NumberFormatException e) {
      return null;
    }
  }

  private static Integer parseIntegerOrNull(String input) {
    if (input == null || input.isBlank()) {
      return null;
    }
    try {
      return Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
      return null;
    }
  }

  private static void tampilkanHasil(HasilKelayakan hasil) {
    System.out.println("  NIM          : " + hasil.getNim());
    System.out.println("  ID Beasiswa  : " + hasil.getIdBeasiswa());
    System.out.println("  Input Valid  : " + hasil.isValid());
    System.out.println("  Status Layak : " + (hasil.isLayak() ? "LAYAK" : "TIDAK LAYAK"));
    System.out.println("  Pesan Sistem : " + hasil.getMessage());
    if (!hasil.getAlasan().isEmpty()) {
      System.out.println("  Alasan       : " + hasil.getAlasan());
    }
    System.out.println("------------------------------------------------------");
  }
}
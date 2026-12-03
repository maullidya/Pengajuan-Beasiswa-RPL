package com.polinema.beasiswa;

/**
 * Kelas utama untuk mendemonstrasikan fitur FR-03 Cek Kelayakan Beasiswa.
 */
public class App {

  /**
   * Titik masuk utama program.
   */
  public static void main(String[] args) {
    KelayakanService service = new KelayakanService();

    System.out.println("=== SIMULASI PENGECEKAN KELAYAKAN BEASISWA (FR-03) ===\n");

    tampilkanHasil(
        "Skenario 1 (Mahasiswa Memenuhi Syarat)",
        service.cekKelayakan("254107060078", "BEA-UNGGULAN", 3.85, 4));

    tampilkanHasil(
        "Skenario 2 (IPK Kurang & Semester Tidak Memenuhi)",
        service.cekKelayakan("254107060099", "BEA-UNGGULAN", 2.65, 2));

    tampilkanHasil(
        "Skenario 3 (Data Input Tidak Lengkap)",
        service.cekKelayakan("", "BEA-UNGGULAN", 3.50, 5));
  }

  private static void tampilkanHasil(String judul, HasilKelayakan hasil) {
    System.out.println(judul);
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
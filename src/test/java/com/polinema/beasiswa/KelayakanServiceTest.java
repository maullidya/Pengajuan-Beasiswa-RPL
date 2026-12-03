package com.polinema.beasiswa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KelayakanServiceTest {

  private KelayakanService service;

  @BeforeEach
  void setUp() {
    service = new KelayakanService();
  }

  @Test
  @DisplayName("Kasus 1: Mahasiswa Layak (IPK 3.75, Semester 4)")
  void testKasus1_LayakBeasiswa() {
    HasilKelayakan hasil = service.cekKelayakan("254107060078", "BEA-01", 3.75, 4);
    System.out.println(
        "[TEST 1] Input(IPK=3.75, Sem=4) -> Layak: "
            + hasil.isLayak()
            + " | Pesan: "
            + hasil.getMessage());

    assertTrue(hasil.isValid());
    assertTrue(hasil.isLayak());
    assertEquals("Mahasiswa memenuhi syarat kelayakan beasiswa", hasil.getMessage());
    assertTrue(hasil.getAlasan().isEmpty());
  }

  @Test
  @DisplayName("Kasus 2: Tidak Layak karena IPK < 3.00 (IPK 2.75, Semester 4)")
  void testKasus2_TidakLayakKarenaIpkKurang() {
    HasilKelayakan hasil = service.cekKelayakan("254107060078", "BEA-01", 2.75, 4);
    System.out.println(
        "[TEST 2] Input(IPK=2.75, Sem=4) -> Layak: "
            + hasil.isLayak()
            + " | Alasan: "
            + hasil.getAlasan());

    assertTrue(hasil.isValid());
    assertFalse(hasil.isLayak());
    assertTrue(hasil.getAlasan().contains("IPK minimal 3.00"));
  }

  @Test
  @DisplayName("Kasus 3: Tidak Layak karena Semester di Luar Rentang 3-8 (Semester 1)")
  void testKasus3_TidakLayakKarenaSemesterDiLuarRentang() {
    HasilKelayakan hasil = service.cekKelayakan("254107060078", "BEA-01", 3.60, 1);
    System.out.println(
        "[TEST 3] Input(IPK=3.60, Sem=1) -> Layak: "
            + hasil.isLayak()
            + " | Alasan: "
            + hasil.getAlasan());

    assertTrue(hasil.isValid());
    assertFalse(hasil.isLayak());
    assertTrue(hasil.getAlasan().contains("Semester harus antara 3 sampai 8"));
  }

  @Test
  @DisplayName("Kasus 4: Gagal Validasi karena NIM Kosong/Null")
  void testKasus4_InputTidakLengkap() {
    HasilKelayakan hasil = service.cekKelayakan(null, "BEA-01", 3.60, 4);
    System.out.println(
        "[TEST 4] Input(NIM=null) -> Valid: "
            + hasil.isValid()
            + " | Pesan: "
            + hasil.getMessage());

    assertFalse(hasil.isValid());
    assertFalse(hasil.isLayak());
    assertEquals("Data input tidak lengkap", hasil.getMessage());
  }
}
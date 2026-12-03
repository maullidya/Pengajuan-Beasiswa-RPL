package com.polinema.beasiswa;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class KelayakanServiceTest {

    private KelayakanService service;

    @BeforeEach
    void setUp() {
        service = new KelayakanService();
    }

    @Test
    void testKasus1_LayakBeasiswa() {
        HasilKelayakan hasil = service.cekKelayakan("254107060078", "BEA-01", 3.75, 4);
        assertTrue(hasil.isValid());
        assertTrue(hasil.isLayak());
        assertTrue(hasil.getAlasan().isEmpty());
    }

    @Test
    void testKasus2_TidakLayakKarenaIpkKurang() {
        HasilKelayakan hasil = service.cekKelayakan("254107060078", "BEA-01", 2.75, 4);
        assertTrue(hasil.isValid());
        assertFalse(hasil.isLayak());
        assertTrue(hasil.getAlasan().contains("IPK minimal 3.00"));
    }

    @Test
    void testKasus3_TidakLayakKarenaSemesterDiLuarRentang() {
        HasilKelayakan hasil = service.cekKelayakan("254107060078", "BEA-01", 3.60, 1);
        assertTrue(hasil.isValid());
        assertFalse(hasil.isLayak());
        assertTrue(hasil.getAlasan().contains("Semester harus antara 3 sampai 8"));
    }

    @Test
    void testKasus4_InputTidakLengkap() {
        HasilKelayakan hasil = service.cekKelayakan(null, "BEA-01", 3.60, 4);
        assertFalse(hasil.isValid());
        assertFalse(hasil.isLayak());
        assertEquals("Data input tidak lengkap", hasil.getMessage());
    }
}
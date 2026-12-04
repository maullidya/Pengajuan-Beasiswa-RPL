package com.polinema.beasiswa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KelayakanService {

    public HasilKelayakan cekKelayakan(String nim, String idBeasiswa, Double ipk, Integer semester) {
        if (nim == null || nim.isBlank() || idBeasiswa == null || idBeasiswa.isBlank()
                || ipk == null || semester == null) {
            return new HasilKelayakan(false, false, nim, idBeasiswa,
                    "Data input tidak lengkap", Collections.emptyList());
        }

        if (ipk < 0.0 || ipk > 4.0) {
            return new HasilKelayakan(false, false, nim, idBeasiswa,
                    "IPK tidak valid (harus 0.00 - 4.00)", Collections.emptyList());
        }

        List<String> alasan = new ArrayList<>();
        if (ipk < 3.0) {
            alasan.add("IPK minimal 3.00");
        }
        if (semester < 3 || semester > 8) {
            alasan.add("Semester harus antara 3 sampai 8");
        }

        if (!alasan.isEmpty()) {
            return new HasilKelayakan(true, false, nim, idBeasiswa,
                    "Mahasiswa tidak memenuhi syarat kelayakan", alasan);
        }

        return new HasilKelayakan(true, true, nim, idBeasiswa,
                "Mahasiswa memenuhi syarat kelayakan beasiswa", Collections.emptyList());
    }
}
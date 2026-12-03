package com.polinema.beasiswa;

import java.util.List;

public class HasilKelayakan {
    private boolean valid;
    private boolean layak;
    private String nim;
    private String idBeasiswa;
    private String message;
    private List<String> alasan;

    public HasilKelayakan(boolean valid, boolean layak, String nim, String idBeasiswa, String message, List<String> alasan) {
        this.valid = valid;
        this.layak = layak;
        this.nim = nim;
        this.idBeasiswa = idBeasiswa;
        this.message = message;
        this.alasan = alasan;
    }

    public boolean isValid() {
        return valid;
    }

    public boolean isLayak() {
        return layak;
    }

    public String getNim() {
        return nim;
    }

    public String getIdBeasiswa() {
        return idBeasiswa;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getAlasan() {
        return alasan;
    }
}
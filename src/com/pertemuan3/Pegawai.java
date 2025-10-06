package com.pertemuan3;

class Pegawai {
    public String nama;
    private String npwp;
    protected String matakuliah;

    Pegawai(String paramNama, String paramNpwp, String paramMatakuliah) {
        nama = paramNama;
        npwp = paramNpwp;
        matakuliah = paramMatakuliah;
    }

    public void tampilData() {
        System.out.println("Nama           : " + nama);
        System.out.println("Npwp           : " + npwp);        
        System.out.println("Mata kuliah    : " + matakuliah);        

    }
    
    private void mengajar() {
        System.out.println("Dosen " + nama + " sedang mengajar " + matakuliah);
    }

    protected void istirahat() {
        System.out.println("Dosen " + nama + " sedang istirahat");
    }
}

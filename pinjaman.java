public class pinjaman {
    private String noPinjaman;
    private double jumlahPinjaman;
    private double bungaPinjaman;
    private int lamaCicilan;

    // No-arg constructor (dipakai di mainAPP)
    public pinjaman() {
        // default
    }

    // Constructor dengan parameter
    public pinjaman(String noPinjaman, double jumlahPinjaman, double bungaPinjaman, int lamaCicilan) {
        this.noPinjaman = noPinjaman;
        this.jumlahPinjaman = jumlahPinjaman;
        this.bungaPinjaman = bungaPinjaman;
        this.lamaCicilan = lamaCicilan;
    }

    // Method: ajukanPinjaman()
    public void ajukanPinjaman() {
        System.out.println("Pinjaman berhasil diajukan.");
        System.out.println("Nomor Pinjaman    : " + noPinjaman);
        System.out.println("Jumlah Pinjaman   : " + jumlahPinjaman);
        System.out.println("Bunga Pinjaman    : " + bungaPinjaman + "%");
        System.out.println("Lama Cicilan      : " + lamaCicilan + " bulan");
    }

    // Method: bayarCicilan()
    public void bayarCicilan() {
        System.out.println("Cicilan untuk pinjaman " + noPinjaman + " telah dibayarkan.");
    }

    // Getter (standar)
    public String getNoPinjaman() { return noPinjaman; }
    public double getJumlahPinjaman() { return jumlahPinjaman; }
    public double getBungaPinjaman() { return bungaPinjaman; }
    public int getLamaCicilan() { return lamaCicilan; }

    // Setter (standar)
    public void setNoPinjaman(String noPinjaman) { this.noPinjaman = noPinjaman; }
    public void setJumlahPinjaman(double jumlahPinjaman) { this.jumlahPinjaman = jumlahPinjaman; }
    public void setBungaPinjaman(double bungaPinjaman) { this.bungaPinjaman = bungaPinjaman; }
    public void setLamaCicilan(int lamaCicilan) { this.lamaCicilan = lamaCicilan; }

    // Alias getter/setter sesuai pemanggilan di mainAPP (lowercase)
    public void setNopinjaman(String nop) { setNoPinjaman(nop); }
    public void setJumlahpinjaman(double jml) { setJumlahPinjaman(jml); }
    public String getNopinjaman() { return getNoPinjaman(); }
    public double getJumlahpinjaman() { return getJumlahPinjaman(); }

    // Method: lihatBiodata()
    public void lihatBiodata() {
        System.out.println("=== DATA PINJAMAN ===");
        System.out.println("No Pinjaman       : " + noPinjaman);
        System.out.println("Jumlah Pinjaman   : " + jumlahPinjaman);
        System.out.println("Bunga Pinjaman    : " + bungaPinjaman + "%");
        System.out.println("Lama Cicilan      : " + lamaCicilan + " bulan");
    }

    // Method: updateData()
    public void updateData() {
        System.out.println("Data pinjaman telah diperbarui.");
    }
}

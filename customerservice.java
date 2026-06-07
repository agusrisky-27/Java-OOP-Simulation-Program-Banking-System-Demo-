public class customerservice extends transaksi {
    private String idCS;
    private String shiftKerja;

    // No-arg constructor (dipakai di mainAPP)
    public customerservice() {
        // default
    }

    // Constructor dengan parameter
    public customerservice(String idCS, String shiftKerja) {
        this.idCS = idCS;
        this.shiftKerja = shiftKerja;
    }

    public void buatRekeningBaru() {
        System.out.println("Risky Suardana Putra " + idCS + " sedang membuat rekening baru.");
    }

    public void bantuNasabah() {
        System.out.println("Risky Suardana Putra " + idCS + " sedang membantu nasabah.");
    }

    @Override
    public void prosestransaksi() {
        System.out.println("Risky Suardana Putra " + idCS + " memproses transaksi nasabah.");
    }

    @Override
    public void cetakBukti() {
        System.out.println("Risky Suardana Putra " + idCS + " mencetak bukti transaksi.");
    }

    // Getter (standar)
    public String getIdCS() {
        return idCS;
    }

    public String getShiftKerja() {
        return shiftKerja;
    }

    // Setter (standar)
    public void setIdCS(String idCS) {
        this.idCS = idCS;
    }

    public void setShiftKerja(String shiftKerja) {
        this.shiftKerja = shiftKerja;
    }

    // Alias setter/getter sesuai pemanggilan di mainAPP (lowercase)
    public void setIdcs(String id) { setIdCS(id); }
    public void setShiftkerja(String shift) { setShiftKerja(shift); }
    public String getIdcs() { return getIdCS(); }
    public String getShiftkerja() { return getShiftKerja(); }

    // Method tambahan
    public void lihatBiodata() {
        System.out.println("=== DATA CUSTOMER SERVICE ===");
        System.out.println("ID CS         : " + idCS);
        System.out.println("Shift Kerja   : " + shiftKerja);
    }
}

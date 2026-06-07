public class teller extends transaksi {
    private String idTeller;
    private String shiftKerja;

    // No-arg constructor (dipakai di mainAPP)
    public teller() {
        // default
    }

    // Constructor dengan parameter
    public teller(String idTeller, String shiftKerja) {
        this.idTeller = idTeller;
        this.shiftKerja = shiftKerja;
    }

    @Override
    public void prosestransaksi() {
        System.out.println("Risky Suardana Putra " + idTeller + " memproses transaksi pada shift " + shiftKerja + ".");
    }

    @Override
    public void cetakBukti() {
        System.out.println("Risky Suardana Putra " + idTeller + " mencetak bukti transaksi.");
    }

    // Getter (standar)
    public String getIdTeller() {
        return idTeller;
    }

    public String getShiftKerja() {
        return shiftKerja;
    }

    // Setter (standar)
    public void setIdTeller(String idTeller) {
        this.idTeller = idTeller;
    }

    public void setShiftKerja(String shiftKerja) {
        this.shiftKerja = shiftKerja;
    }

    // Alias setter/getter sesuai pemanggilan di mainAPP (lowercase)
    public void setIdteller(String id) { setIdTeller(id); }
    public void setShiftkerja(String shift) { setShiftKerja(shift); }
    public String getIdteller() { return getIdTeller(); }
    public String getShiftkerja() { return getShiftKerja(); }

    // Method tambahan
    public void lihatBiodata() {
        System.out.println("=== DATA TELLER ===");
        System.out.println("ID Teller     : " + idTeller);
        System.out.println("Shift Kerja   : " + shiftKerja);
    }
}

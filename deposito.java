public class deposito {
    private String noDeposito;
    private double jumlahDeposito;
    private double bungaDeposito;
    private int jangkaWaktu;

    // No-arg constructor (dipakai di mainAPP)
    public deposito() {
        // default
    }

    // Constructor dengan parameter (perbaiki penamaan parameter)
    public deposito(String nodeposito, double jumlahdeposito, double bungaDeposito, int jangkaWaktu) {
        this.noDeposito = nodeposito;
        this.jumlahDeposito = jumlahdeposito;
        this.bungaDeposito = bungaDeposito;
        this.jangkaWaktu = jangkaWaktu;
    }

    // Method: bukaDeposito()
    public void bukaDeposito() {
        System.out.println("Deposito berhasil dibuka.");
        System.out.println("Nomor Deposito     : " + noDeposito);
        System.out.println("Jumlah Deposito    : " + jumlahDeposito);
        System.out.println("Bunga Deposito     : " + bungaDeposito + "%");
        System.out.println("Jangka Waktu       : " + jangkaWaktu + " bulan");
    }

    // Method: cairkanDeposito()
    public void cairkanDeposito() {
        System.out.println("Deposito dengan nomor " + noDeposito + " telah dicairkan.");
    }

    // Getter (versi dengan "Deposito" dan versi dengan "deposito" agar cocok dengan mainAPP)
    public String getNoDeposito() { return noDeposito; }
    public double getJumlahDeposito() { return jumlahDeposito; }
    public double getBungaDeposito() { return bungaDeposito; }
    public int getJangkaWaktu() { return jangkaWaktu; }

    // Versi nama getter sesuai pola mainAPP (deposito lower-case)
    public String getNodeposito() { return noDeposito; }
    public double getJumlahdeposito() { return jumlahDeposito; }

    // Setter (versi dengan "Deposito")
    public void setNoDeposito(String noDeposito) { this.noDeposito = noDeposito; }
    public void setJumlahDeposito(double jumlahDeposito) { this.jumlahDeposito = jumlahDeposito; }
    public void setBungaDeposito(double bungaDeposito) { this.bungaDeposito = bungaDeposito; }
    public void setJangkaWaktu(int jangkaWaktu) { this.jangkaWaktu = jangkaWaktu; }

    // Versi nama setter sesuai pola mainAPP (deposito lower-case)
    public void setNodeposito(String nodeposito) { this.noDeposito = nodeposito; }
    public void setJumlahdeposito(double jumlahdeposito) { this.jumlahDeposito = jumlahdeposito; }

    // Method: lihatBiodata()
    public void lihatBiodata() {
        System.out.println("=== DATA DEPOSITO ===");
        System.out.println("No Deposito       : " + noDeposito);
        System.out.println("Jumlah Deposito   : " + jumlahDeposito);
        System.out.println("Bunga Deposito    : " + bungaDeposito + "%");
        System.out.println("Jangka Waktu      : " + jangkaWaktu + " bulan");
    }

    // Method: updateData()
    public void updateData() {
        System.out.println("Data deposito telah diperbarui.");
    }
}

public class tabungan {
    private String noRekening;
    private double saldo;
    private double bunga;

    // Constructor
    public tabungan(String noRekening, double saldo, double bunga) {
        this.noRekening = noRekening;
        this.saldo = saldo;
        this.bunga = bunga;
    }

    // Method: setorTunai()
    public void setorTunai(double jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            System.out.println("Setor tunai berhasil. Jumlah: " + jumlah);
        } else {
            System.out.println("Jumlah setor harus lebih dari 0.");
        }
    }

    // Method: tarikTunai()
    public void tarikTunai(double jumlah) {
        if (jumlah > 0 && jumlah <= saldo) {
            saldo -= jumlah;
            System.out.println("Tarik tunai berhasil. Jumlah: " + jumlah);
        } else {
            System.out.println("Saldo tidak cukup atau jumlah tidak valid.");
        }
    }

    // Method: cekSaldo()
    public void cekSaldo() {
        System.out.println("Saldo saat ini: " + saldo);
    }

    // Getter
    public String getNoRekening() {
        return noRekening;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getBunga() {
        return bunga;
    }

    // Setter
    public void setNoRekening(String noRekening) {
        this.noRekening = noRekening;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setBunga(double bunga) {
        this.bunga = bunga;
    }

    // Method tambahan: lihatBiodata()
    public void lihatBiodata() {
        System.out.println("=== Data Tabungan ===");
        System.out.println("No Rekening : " + noRekening);
        System.out.println("Saldo       : " + saldo);
        System.out.println("Bunga       : " + bunga + "%");
    }

    // Method tambahan: updateData()
    public void updateData() {
        System.out.println("Data tabungan telah diperbarui.");
    }
}

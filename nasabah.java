public class nasabah {
    private String idNasabah;
    private String nama;
    private String alamat;
    private String noTelp;
    private String email;

    // No-arg constructor (dipakai di mainAPP)
    public nasabah() {
        // default
    }

    // Constructor dengan parameter
    public nasabah(String idNasabah, String nama, String alamat, String noTelp, String email) {
        this.idNasabah = idNasabah;
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.email = email;
    }

    // Method: lihatBiodata()
    public void lihatBiodata() {
        System.out.println("=== Biodata Nasabah ===");
        System.out.println("ID Nasabah : " + idNasabah);
        System.out.println("Nama       : " + nama);
        System.out.println("Alamat     : " + alamat);
        System.out.println("No. Telp   : " + noTelp);
        System.out.println("Email      : " + email);
    }

    // Method: updateData()
    public void updateData() {
        System.out.println("Data nasabah telah diperbarui.");
    }

    // Setter & Getter (versi CamelCase)
    public void setIdNasabah(String id) { this.idNasabah = id; }
    public String getIdNasabah() { return this.idNasabah; }
    public void setNama(String n) { this.nama = n; }
    public String getNama() { return this.nama; }
    public void setAlamat(String a) { this.alamat = a; }
    public String getAlamat() { return this.alamat; }
    public void setNoTelp(String t) { this.noTelp = t; }
    public String getNoTelp() { return this.noTelp; }
    public void setEmail(String e) { this.email = e; }
    public String getEmail() { return this.email; }

    // Additional setters with lowercase names to match mainAPP usage
    public void setIdnasabah(String id) { setIdNasabah(id); }
    public void setNotelp(String t) { setNoTelp(t); }
    public void setAlamatLower(String a) { setAlamat(a); } // if mainAPP uses setAlamat, this still matches
    public void setEmailLower(String e) { setEmail(e); }

    // Method tambahan yang diminta: tampilkanInfo()
    public void tampilkanInfo() {
        System.out.println("Nasabah: " + nama + " (ID: " + idNasabah + ")");
    }
}

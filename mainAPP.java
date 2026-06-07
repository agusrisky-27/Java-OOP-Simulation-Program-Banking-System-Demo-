public class mainAPP {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  APLIKASI SIMULASI PERBANKAN SEDERHANA  ");
        System.out.println("==========================================");

        // --- 1. DEMO CLASS NASABAH ---
        System.out.println("\n\n=== 1. DEMO CLASS NASABAH ===");
        // Menggunakan constructor dengan parameter
        nasabah nasabah1 = new nasabah("N001", "Risky", "Desa Sudimara,Jelae", "081234567890", "agusrisky@mail.com");
        nasabah1.lihatBiodata();
        nasabah1.tampilkanInfo();
        nasabah1.updateData();

        // Menggunakan no-arg constructor dan setter (alias lowercase)
        nasabah nasabah2 = new nasabah();
        nasabah2.setIdnasabah("N002");
        nasabah2.setNama("Deva");
        nasabah2.setAlamat("Jl. Gatot Subroto No. 20");
        nasabah2.setNotelp("085678901234");
        nasabah2.setEmail("deva@mail.com");
        System.out.println("\n--- Data Nasabah 2 (setelah setter) ---");
        nasabah2.lihatBiodata();

        // --- 2. DEMO CLASS TABUNGAN ---
        System.out.println("\n\n=== 2. DEMO CLASS TABUNGAN ===");
        // Menggunakan constructor dengan parameter
        tabungan tabungan1 = new tabungan("T987654", 1500000.00, 1.5);
        tabungan1.lihatBiodata();

        // Melakukan transaksi
        tabungan1.setorTunai(500000.00);
        tabungan1.cekSaldo();
        tabungan1.tarikTunai(200000.00);
        tabungan1.cekSaldo();
        tabungan1.tarikTunai(3000000.00); // Saldo tidak cukup
        tabungan1.updateData();

        // --- 3. DEMO CLASS DEPOSITO ---
        System.out.println("\n\n=== 3. DEMO CLASS DEPOSITO ===");
        // Menggunakan no-arg constructor dan setter (alias lowercase)
        deposito depo1 = new deposito();
        depo1.setNodeposito("D112233");
        depo1.setJumlahdeposito(500000.00);
        depo1.setBungaDeposito(5.0);
        depo1.setJangkaWaktu(12);

        depo1.lihatBiodata();
        depo1.bukaDeposito();
        depo1.updateData();
        depo1.cairkanDeposito();

        // --- 4. DEMO CLASS PINJAMAN ---
        System.out.println("\n\n=== 4. DEMO CLASS PINJAMAN ===");
        // Menggunakan no-arg constructor dan setter (alias lowercase)
        pinjaman pinj1 = new pinjaman();
        pinj1.setNopinjaman("P445566");
        pinj1.setJumlahpinjaman(100000.00);
        pinj1.setBungaPinjaman(8.0);
        pinj1.setLamaCicilan(24);

        pinj1.lihatBiodata();
        pinj1.ajukanPinjaman();
        pinj1.bayarCicilan();
        pinj1.updateData();

        // --- 5. DEMO CLASS TELLER (Inheritance & Polymorphism) ---
        System.out.println("\n\n=== 5. DEMO CLASS TELLER ===");
        // Menggunakan no-arg constructor dan setter (alias lowercase)
        teller tlr1 = new teller();
        tlr1.setIdteller("TLR001");
        tlr1.setShiftkerja("Pagi");
        tlr1.lihatBiodata();

        // Memanggil method dari parent class (transaksi) yang di-override
        tlr1.prosestransaksi();
        tlr1.cetakBukti();

        // --- 6. DEMO CLASS CUSTOMERSERVICE (Inheritance & Polymorphism) ---
        System.out.println("\n\n=== 6. DEMO CLASS CUSTOMERSERVICE ===");
        // Menggunakan constructor dengan parameter
        customerservice cs1 = new customerservice("CS005", "Siang");
        cs1.lihatBiodata();

        // Memanggil method unik
        cs1.buatRekeningBaru();
        cs1.bantuNasabah();

        // Memanggil method dari parent class (transaksi) yang di-override
        cs1.prosestransaksi();
        cs1.cetakBukti();

        // --- 7. DEMO POLYMORPHISM PADA TRANSAKSI ---
        System.out.println("\n\n=== 7. DEMO POLYMORPHISM TRANSAKSI ===");
        transaksi trTeller = new teller("TLR002", "Malam");
        transaksi trCS = new customerservice("CS008", "Pagi");
        transaksi trUmum = new transaksi();

        trTeller.prosestransaksi(); // Output dari class teller
        trCS.prosestransaksi();     // Output dari class customerservice
        trUmum.prosestransaksi();   // Output dari class transaksi

        System.out.println("\n==========================================");
        System.out.println("      SIMULASI SELESAI DILAKSANAKAN       ");
        System.out.println("==========================================");
    }
}
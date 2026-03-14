package kopikita;

public class Pelanggan {
    // static counter buat ngelacak urutan, nempel di class
    private static int counter = 1; 
    
    private String idPelanggan;
    private String nama;
    private int nomorMeja;
    
    public Pelanggan(String nama, int nomorMeja) {
        // String.format("%03d") itu biar angkanya selalu 3 digit (001, 002, dst)
        this.idPelanggan = String.format("C%03d", counter++); 
        this.nama = nama;
        this.nomorMeja = nomorMeja;
    }
    
    // Bikin getter buat nampilin nama di rekap nanti
    public String getNama() {
        return this.nama;
    }
}
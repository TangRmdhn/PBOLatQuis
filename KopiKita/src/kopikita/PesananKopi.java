package kopikita;

public abstract class PesananKopi{
    private String namaKopi;
    private int hargaDasar;
    private Pelanggan pelanggan;
    
    public PesananKopi(String namaKopi, int hargaDasar, Pelanggan pelanggan) throws DataPesananTidakValidException{
        if(hargaDasar <= 0){
            throw new DataPesananTidakValidException("Gagal: Harga tidak valid");
        }
        this.namaKopi = namaKopi;
        this.hargaDasar = hargaDasar;
        this.pelanggan = pelanggan;   
    }
    
    public int getHargaDasar(){
        return this.hargaDasar;
    }
    
    public abstract int hitungTotalHarga();
    
    public Pelanggan getPelanggan(){
        return this.pelanggan;
    }
    
    public String getNamaKopi(){
        return this.namaKopi;
    }
}

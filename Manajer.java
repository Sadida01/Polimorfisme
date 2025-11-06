package pegawai;

public class Manajer extends Pegawai{
    public int Tunjangan;
    
    @Override
    public void tampilData() {
        super.tampilData();
        System.out.println("TUNJANGAN" + Tunjangan);
    }
}

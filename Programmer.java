package pegawai;

public class Programmer extends Pegawai {
    public int bonus;
    int Bonus;
    
    @Override
    public void tampilData(){
        super.tampilData();
        System.out.println("BONUS" + bonus);
    }
}

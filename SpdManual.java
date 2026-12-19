public class SpdManual extends Sepeda {
    int jumlahGigi;
    public SpdManual(String merek, String warna, int jumlahGigi) {
        super(merek, warna);
        this.jumlahGigi = jumlahGigi;
    }
    public String toString() {
        String str = super.toString();
        return (str + "\nMempunyai " + this.jumlahGigi + " gigi,");
    }
}

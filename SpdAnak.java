public class SpdAnak extends SpdManual {
    int jumlahRoda;

    public SpdAnak(String merek, String warna, int jumlahGigi, int jumlahRoda) {
        super(merek, warna, jumlahGigi); // harus di line awal
        this.jumlahRoda = jumlahRoda;
    }

    public String myToString() {
        String str = super.toString();
        return (str + "\nDan memiliki " + this.jumlahRoda + " roda");
    }

    public static void main(String[] args) {
        SpdManual polygon = new SpdManual("Polygon", "Pink", 6);
        SpdAnak pacific = new SpdAnak("Pacific", "Hitam", 3, 4);
        System.out.println(polygon.toString());
        System.out.println();
        System.out.println(pacific.myToString());
    }
}


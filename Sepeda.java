public class Sepeda {
    String merek;
    String warna;
    public Sepeda(String merek, String warna) {
        this.merek = merek;
        this.warna = warna;
    }
    public String toString() {
        String str = "Sepedaku bermerek " + this.merek + ", warnanya " + this.warna;
        return str;
    }
}


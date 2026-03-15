public class lingkaran {
    int alas, tinggi;
    public lingkaran(int alas) {
        this.alas = alas;
    }
    //Constructor untuk nomor 3
    public lingkaran(String alas, String tinggi) {
        this.alas = parseToInt(alas);
        this.tinggi = parseToInt(tinggi);
    }
    //Method untuk merubah tipe data String menjadi int
    public int parseToInt (String angka) {
        return Integer.parseInt(angka);
    }
    public lingkaran(int alas, int tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    public void setAlas(int alas) {
        this.alas = alas;
    }
    public void setTinggi(int tinggi) {
        this.tinggi = tinggi;
    }
    public int getAlas() {
        return alas;
    }
    public int getTinggi() {
        return tinggi;
    }
    public double hitungLuas() {
        double hasil = (double) (getTinggi() * getAlas())/2;
        return hasil;
    }
    public void displayMessage() {
        System.out.println("Hitung Luas : " + hitungLuas());
    }
}

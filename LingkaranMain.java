public class LingkaranMain {
    public static void main (String[] args) {
        lingkaran l = new lingkaran(3);
        l.setTinggi(10);
        l.displayMessage();
        lingkaran l2 = new lingkaran(4, 10);
        l2.displayMessage();
        //instansiasi dengan memanggil constructor String
        lingkaran Lstring = new lingkaran("7", "12");
        Lstring.displayMessage();
    }
}

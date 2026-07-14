import java.util.ArrayList;
import java.util.List;

// ==========================================
// GuildBoard.java
// OBSERVER PATTERN -> ini adalah "Subject/Publisher".
// GuildBoard tidak tahu-menahu detail Hero itu apa (Loose Coupling),
// dia cuma kenal tipe GuildMember (interface). Jadi GuildBoard bisa
// broadcast misi ke SIAPAPUN yang implements GuildMember, gak cuma Hero.
// ==========================================
public class GuildBoard {

    // Daftar semua Observer (anggota Guild) yang terdaftar
    private List<GuildMember> daftarMember = new ArrayList<>();

    // Method untuk mendaftarkan member baru ke papan misi
    public void addMember(GuildMember m) {
        daftarMember.add(m);
    }

    // Method untuk menerbitkan misi baru ke SEMUA member yang terdaftar
    public void terbitkanMisi(String namaMisi) {

        // Loop ke semua member, panggil terimaMisi() satu-satu (broadcast notifikasi)
        for (GuildMember m : daftarMember) {
            m.terimaMisi(namaMisi);
        }

        // Panggil LoggerSingleton (Singleton Pattern) untuk mencatat sejarah
        // penerbitan misi ini ke satu Log Server yang sama/terpusat.
        // Kita TIDAK bikin `new LoggerSingleton()` di sini -> kita ambil
        // instance TUNGGAL yang sudah ada lewat getInstance(), supaya
        // semua log dari seluruh aplikasi tercatat di objek Logger yang SAMA.
        LoggerSingleton.getInstance().catat("Misi '" + namaMisi + "' diterbitkan ke " + daftarMember.size() + " member");
    }
}

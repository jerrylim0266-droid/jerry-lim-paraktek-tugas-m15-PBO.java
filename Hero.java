// ==========================================
// Hero.java
// Implementasi konkret dari Observer (GuildMember).
// Setiap Hero yang terdaftar di GuildBoard akan otomatis dipanggil
// method terimaMisi()-nya setiap kali ada misi baru diterbitkan.
// ==========================================
public class Hero implements GuildMember {

    private String nama;

    public Hero(String nama) {
        this.nama = nama;
    }

    @Override
    public void terimaMisi(String namaMisi) {
        System.out.println("Hero " + nama + " siap menjalankan misi: " + namaMisi);
    }
}

// ==========================================
// MainGuild.java
// Membuktikan kombinasi Singleton Pattern (LoggerSingleton) dan
// Observer Pattern (GuildBoard -> GuildMember) berjalan bersamaan.
// ==========================================
public class MainGuild {
    public static void main(String[] args) {

        // 1. Buat 1 GuildBoard (Subject/Publisher)
        GuildBoard papanMisi = new GuildBoard();

        // 2. Buat 3 Hero (Observer) dan daftarkan ke GuildBoard
        Hero hero1 = new Hero("Arion");
        Hero hero2 = new Hero("Lyra");
        Hero hero3 = new Hero("Ferro");

        papanMisi.addMember(hero1);
        papanMisi.addMember(hero2);
        papanMisi.addMember(hero3);

        System.out.println("=== 3 Hero berhasil bergabung ke Guild ===\n");

        // 3. Terbitkan 1 misi -> otomatis broadcast ke semua Hero + tercatat di Logger
        papanMisi.terbitkanMisi("Basmi Naga di Gunung Merapi");
    }
}

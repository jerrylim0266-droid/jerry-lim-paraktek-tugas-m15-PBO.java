// ==========================================
// GuildMember.java
// OBSERVER PATTERN -> ini adalah kontrak "Observer".
// Semua class yang mau jadi anggota Guild dan mau menerima notifikasi
// misi WAJIB implements interface ini dan isi method terimaMisi().
// ==========================================
public interface GuildMember {
    void terimaMisi(String namaMisi);
}

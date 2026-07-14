// ==========================================
// LoggerSingleton.java
// SINGLETON PATTERN -> memastikan HANYA ADA SATU objek Logger di seluruh
// aplikasi, supaya semua pencatatan log (Log Server) terpusat di satu
// tempat yang sama (tidak ada Logger versi kedua yang bisa bikin
// log tercecer di database/objek berbeda).
// ==========================================
public class LoggerSingleton {

    // 1. Instance tunggal disimpan sebagai static, dibuat sekali saja
    private static LoggerSingleton instance;

    // 2. Constructor DIBUAT PRIVATE -> mencegah orang lain bikin objek
    //    baru pakai `new LoggerSingleton()` dari luar class ini
    private LoggerSingleton() {
        System.out.println("[LoggerSingleton] Instance Logger baru saja dibuat...");
    }

    // 3. Pintu masuk satu-satunya untuk mendapatkan instance Logger.
    //    Kalau instance belum ada, baru dibuat (lazy initialization).
    //    Kalau sudah ada, langsung dikembalikan objek yang SAMA.
    public static LoggerSingleton getInstance() {
        if (instance == null) {
            instance = new LoggerSingleton();
        }
        return instance;
    }

    // Method utama Logger -> mencatat event ke "Log Server"
    public void catat(String event) {
        System.out.println("LOG SERVER: [" + event + "]");
    }
}

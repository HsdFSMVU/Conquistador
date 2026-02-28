module Conquistador {
    requires javafx.controls;
    requires java.sql; // <--- YENİ EKLENEN SATIR
    
    // Sadece senin yeni oluşturduğun 'app' paketini dışarı açıyoruz
    exports app;
}
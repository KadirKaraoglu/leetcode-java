# 605. Can Place Flowers

- Link: https://leetcode.com/problems/can-place-flowers/
- Tarih: 2026-11-28
- Konu: Greedy (LeetCode 75, NeetCode 150'de yok)
- Durum: İpucuyla çözdüm
- Kalıp: Soldan sağa git, saksı ve iki komşusu boşsa hemen dik ve işaretle
- Karmaşıklık (v2): Zaman O(n), Alan O(1) (girdi dizisi değiştiriliyor)

## İlk çözümdeki hatalar
- İlk fikir sadece en uzun boşluk grubuna bakıyordu (`max > 2*n`): çiçekler farklı gruplara dikilebilir, kenarlar da ortadaki gruplardan farklı.
- `fb == 0` ile indeks, değer yerine karşılaştırıldı; padding sonrası `flowerbed` yerine `padded` kullanılmalıydı.
- Dikilen saksı işaretlenmedi (`padded[i] = 1`) → yan yana çiçek sayıldı.
- Sol komşu kontrolü unutuldu, sonra `||` ile eklendi: kural "üçü birden boş" → `&&`.
- `a > n` yerine `a >= n` olmalı (`[0], n=1` ve `n=0` durumları).
- Sol kontrol eksikliği ile `a > n` hatası örneklerde birbirini kapattı.

## v1 → v2
- Padding kopyası kaldırıldı: O(n) → O(1) ek alan (bedeli: girdi dizisi değiştiriliyor).
- Kenarlar döngüden önce ayrı `if` bloklarıyla ele alındı; döngü `1..length-2`.
- `count >= n` olunca erken `return true`.
- `a` → `count`.
- v2 sırasındaki hatalar: kenarlarda dikilen saksı işaretlenmedi (`[0,0,0]` → 3 sayıldı), uzunluk 1'de `flowerbed[1]` → `ArrayIndexOutOfBoundsException`. Uzunluk 1 + boş saksı için özel kontrol eklendi; `[1]` durumu `&&` kısa devresi sayesinde çökmüyor.

## Ders
- Padding (sentinel) kenar kontrollerini ortadan kaldırır; Java'da `System.arraycopy` ile yapılır.
- Kuralı önce Türkçe yaz ("saksı boş, sol boş, sağ boş"), sonra koda çevir: hepsi → `&&`.
- İki hata birbirini kapatıp örnekleri geçirebilir: tek eleman, `n = 0`, kenarda boşluk gibi edge case'leri dene.
- Aynı mantığı (kontrol, say, işaretle) birden çok yerde yazmak hata üretir; bu soruda hatalar hep kenar kopyalarından çıktı.
- Tekrarda dene: tek döngüyle tüm indeksleri gez, kenar durumunu koşulun içine göm (kısa devre `||` indeks taşmasını önler).

## Tekrar
- 2026-12-01: planlandı

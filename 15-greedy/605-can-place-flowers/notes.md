# 605. Can Place Flowers

- Link: https://leetcode.com/problems/can-place-flowers/
- Tarih: 2026-11-28
- Konu: Greedy (LeetCode 75, NeetCode 150'de yok)
- Durum: İpucuyla çözdüm
- Kalıp: Soldan sağa git, saksı ve iki komşusu boşsa hemen dik ve işaretle
- Karmaşıklık (v1): Zaman O(n), Alan O(n) (padding kopyası)

## İlk çözümdeki hatalar
- İlk fikir sadece en uzun boşluk grubuna bakıyordu (`max > 2*n`): çiçekler farklı gruplara dikilebilir, kenarlar da ortadaki gruplardan farklı.
- `fb == 0` ile indeks, değer yerine karşılaştırıldı; padding sonrası `flowerbed` yerine `padded` kullanılmalıydı.
- Dikilen saksı işaretlenmedi (`padded[i] = 1`) → yan yana çiçek sayıldı.
- Sol komşu kontrolü unutuldu, sonra `||` ile eklendi: kural "üçü birden boş" → `&&`.
- `a > n` yerine `a >= n` olmalı (`[0], n=1` ve `n=0` durumları).
- Sol kontrol eksikliği ile `a > n` hatası örneklerde birbirini kapattı.

## v1 → v2
- v2 henüz yazılmadı. Öneriler:
  - Padding yerine kenar kontrolü (`i == 0 || ...`) ile O(1) alan (girdiyi değiştirme bedeli).
  - `a >= n` olunca erken `return true`.
  - `a` yerine anlamlı isim (`count` / `planted`).

## Ders
- Padding (sentinel) kenar kontrollerini ortadan kaldırır; Java'da `System.arraycopy` ile yapılır.
- Kuralı önce Türkçe yaz ("saksı boş, sol boş, sağ boş"), sonra koda çevir: hepsi → `&&`.
- İki hata birbirini kapatıp örnekleri geçirebilir: tek eleman, `n = 0`, kenarda boşluk gibi edge case'leri dene.

## Tekrar
- 2026-12-01: planlandı

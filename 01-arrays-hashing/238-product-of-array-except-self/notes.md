# 238. Product of Array Except Self

- Link: https://leetcode.com/problems/product-of-array-except-self/
- Tarih: 2026-11-29
- Konu: Arrays & Hashing
- Durum: Birlikte çözdük
- Kalıp: i hariç çarpım = sol çarpım × sağ çarpım; solu soldan sağa, sağı sağdan sola birer turda biriktir (prefix/suffix)
- Karmaşıklık (v1): Zaman O(n), Alan O(n) (`eth` ve `hte` dizileri)

## İlk çözümdeki hatalar
- İlk fikir: toplam çarpım / nums[i] → bölme yasak ve 0'da patlıyor.
- Öncesi ile sonrasını aynı turda, soldan sağa hesaplamaya çalıştı → "sonrası" küçüldüğü için bölme gerekiyor gibi göründü. Çözüm: her birini kendi kolay yönünde ayrı turda hesapla.
- Kodda:
  - `hte` tanımlanmadan kullanıldı (derleme hatası).
  - Çarpım yerine `+` kullanıldı.
  - Sağ döngü `i = nums.length`'ten başladı (`ArrayIndexOutOfBounds`) ve `i-1` komşusuna baktı; doğrusu `i = n-2`'den 0'a, `hte[i+1] * nums[i+1]`.
  - Sonuç döngüsü `i = 1`'den başladı → `result[0]` 0 kaldı.
- Tablo (`öncesi [1,1,2,6]`, `sonrası [24,12,4,1]`) ve sağdan sola fikri kendisinden çıktı.

## v1 → v2
- v2 yazılmadı, tekrarda denenecek: O(1) ek alan (çıktı dizisi sayılmaz).
  - Sol çarpımları doğrudan `result` içine yaz.
  - Sağ çarpımlar için dizi yerine tek bir değişken tut, sağdan sola giderken `result[i]` ile çarp ve güncelle.

## Ders
- "Kendisi hariç" / "sol ve sağ taraf" gördüğünde prefix/suffix düşün.
- İki yönlü bilgi gerekiyorsa iki ayrı tur at (soldan sağa + sağdan sola); tek turda zorlamak bölme/geri alma gerektirir.
- Boş çarpımın değeri 1'dir (toplamda 0 olduğu gibi).
- Döngü sınırlarını `i-1` / `i+1` erişimine göre seç: hangi indekste dizinin dışına çıkıyorsun?

## Tekrar
- 2026-12-02: planlandı (v2'yi O(1) ek alanla yaz)

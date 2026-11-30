# 334. Increasing Triplet Subsequence

- Link: https://leetcode.com/problems/increasing-triplet-subsequence/
- Tarih: 2026-11-29
- Konu: Greedy (LeetCode 75, NeetCode 150'de yok)
- Durum: İpucuyla çözdüm
- Kalıp: İki aday değer tut (en küçük, önünde küçüğü olan en küçük); daha küçük gelen adayı değiştirir, ikisinden de büyük gelen üçlüyü tamamlar
- Karmaşıklık (v2): Zaman O(n), Alan O(1)

## İlk çözümdeki hatalar
- 1. deneme: tek aday (`j`) + sayaç; büyük bir orta eleman seçilince ona takılı kaldı → `[1,5,2,3]` false döndü.
- 2. deneme: iki aday ama `count` her değişimde arttı → aday değiştirmek zinciri uzatmak sanıldı (`[1,5,3]` → true); ilk aday hiç küçülmedi (`[5,6,1,2,3]` → false).
- 3. deneme: mantık doğru ama adaylar `0` ile başlatıldı → hiç sayı görmeden dolu aday gibi davrandı (`[5,4,3,2,1]` → true). Doğrusu `Integer.MAX_VALUE`.
- LeetCode'un üç örneği ilk (yanlış) denemeyi de geçiyordu.

## v1 → v2
- Kullanılmayan `count` silindi.
- Üç ayrı `if` → `if / else if / else if`: her sayı tek bir duruma düşer.
- İyileştirilebilir:
  - `else if` içindeki `nums[i] > j` her zaman doğru (ilk dal tutmadıysa), silinebilir; son `else if (nums[i] > s)` düz `else` olabilir.
  - `j` / `s` → `first` / `second`.
- Runtime 3 ms vs 2 ms farkı gürültü (sunucu yükü, JVM ısınması); ölçülen şey Big-O.

## Ders
- "Aday tut, daha iyisi gelince değiştir" greedy kalıbı: daha küçük aday her zaman daha iyi, çünkü onu geçmek daha kolay.
- Bir adayı değiştirmek zinciri uzatmak değildir; sayaç yerine adayların dolu olup olmamasına bak.
- "Minimum" takibinde başlangıç `Integer.MAX_VALUE`; 0 ile başlatmak sahte aday üretir.
- Kesin büyüklük (`<`) isteniyorsa eşit durumları da "değiştir" dalına koy (`<=`), `[2,4,4]` → false.
- Örnek testleri geçmek doğruluk değil; kaba kuvvetle rastgele karşılaştır.

## Tekrar
- 2026-12-02: planlandı

# 1768. Merge Strings Alternately

- Link: https://leetcode.com/problems/merge-strings-alternately/
- Tarih: 2026-11-28
- Konu: Two Pointers
- Durum: Kendim çözdüm
- Kalıp: İki diziyi aynı anda gez, biri bitince kalanı ekle
- Karmaşıklık (v2): Zaman O(n+m), Alan O(n+m)

## İlk çözümdeki hatalar
- `return s;` eksikti, derlenmedi.
- Döngüde `i` hem indeks hem sayaç olarak kullanıldı (döngü içinde ekstra `i++`): yanlış harf alındı ve `StringIndexOutOfBoundsException` oluştu.

## v1 → v2
- `s = s + ...` yerine `StringBuilder`: O((n+m)²) → O(n+m).
- 5 satırlık if-else yerine `Math.min`.
- Son if-else gereksiz: iki kelimeye de `substring(min)` eklenebilir, kısa olan boş string verir.

## Ders
- Döngüde String birleştirme yapma, `StringBuilder` kullan.
- Alternatif: `while (i < n || j < m)` ile iki pointer.

## Tekrar
- 2026-12-05: planlandı

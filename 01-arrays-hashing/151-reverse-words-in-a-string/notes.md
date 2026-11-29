# 151. Reverse Words in a String

- Link: https://leetcode.com/problems/reverse-words-in-a-string/
- Tarih: 2026-11-29
- Konu: Arrays & Strings (LeetCode 75, NeetCode 150'de yok)
- Durum: Kendim çözdüm
- Kalıp: Sondan gez; boşlukları atla, kelimenin sonunu işaretle, başına kadar geri git, kelimeyi StringBuilder'a ekle
- Karmaşıklık (v2): Zaman O(n), Alan O(n) (çıktı + `char[]` kopyası)

## İlk çözümdeki hatalar
- Hata yok, ilk denemede çalıştı (`strip` + `split("\\s+")` + ters gezme + `String.join`).
- `if (!equals(" "))` gereksiz: `split("\\s+")` hiçbir zaman `" "` parçası üretmez. `strip` olmasaydı sorun `" "` değil boş string `""` olurdu (`"  hello".split("\\s+")` → `["", "hello"]`).

## v1 → v2
- `split` / `List` kullanılmadan, sondan iki işaretçiyle (`fp` kelime başını arar, `sp` kelime sonunu tutar) elle ayrıştırma.
- v2 sırasındaki hatalar:
  - İç döngüde `fp >= 0` kontrolü yoktu → string'in başındaki kelimede `c[-1]` (`ArrayIndexOutOfBounds`). Baştaki boşluklar örneklerde hatayı gizledi.
  - `substring(fp+1, sp)` → bitiş indeksi dahil değil, son harf kayboldu (`"worl"`); doğrusu `sp+1`.
  - Kelimeler arasına boşluk eklenmemişti.
- İyileştirilebilir:
  - `substring(...) + " "` iki geçici String üretir → `sb.append(s, fp+1, sp+1).append(' ')`.
  - Sondaki `strip()` yerine boşluğu kelimeden önce ekle: `if (sb.length() > 0) sb.append(' ');`.
  - `char[] c` kopyası gereksiz, `s.charAt(fp)` yeterli.

## Ders
- Kütüphane fonksiyonunun ne döndürdüğünü bil: `split` regex'i boş string üretebilir, `List.of` değiştirilemez (`Collections.reverse` → `UnsupportedOperationException`).
- Mülakatta bu soru genelde "split kullanmadan" istenir → sondan iki işaretçiyle elle ayrıştır.
- İç içe döngüde iç döngü de dış döngünün sınır kontrolünü tekrar etmeli (`fp >= 0 && ...`).
- `substring(begin, end)`: `end` dahil değil.
- Ayraç eklerken "her elemandan önce, ilki hariç" kalıbı sondaki fazla ayracı önler.

## Tekrar
- 2026-12-06: planlandı

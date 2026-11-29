# 1431. Kids With the Greatest Number of Candies

- Link: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
- Tarih: 2026-11-28
- Konu: Arrays & Hashing (LeetCode 75, NeetCode 150'de yok)
- Durum: Kendim çözdüm
- Kalıp: İki geçiş: önce global bilgiyi (max) topla, sonra her elemanı onunla karşılaştır
- Karmaşıklık (v2): Zaman O(n), Alan O(1) ek (sonuç listesi hariç)

## İlk çözümdeki hatalar
- Yok, ilk denemede doğru.

## v1 → v2
- `if (koşul) add(false) else add(true)` yerine doğrudan `list.add(c >= max - extraCandies)`.
- İndeksli döngüler yerine `for (int c : candies)`, max için `Math.max`.
- `new ArrayList<>(candies.length)`: boyut baştan belli, yeniden boyutlandırma olmaz.

## Ders
- Boolean ifadeyi if-else ile true/false'a çevirme; ifadeyi doğrudan kullan.
- Koşulu sorunun diliyle yazmak okunabilirliği artırır: `c + extraCandies >= max`.

## Tekrar
- 2026-12-05: planlandı

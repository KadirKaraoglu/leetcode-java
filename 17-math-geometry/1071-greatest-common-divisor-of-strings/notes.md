# 1071. Greatest Common Divisor of Strings

- Link: https://leetcode.com/problems/greatest-common-divisor-of-strings/
- Tarih: 2026-11-28
- Konu: Math & Geometry (LeetCode 75, NeetCode 150'de yok)
- Durum: İpucuyla çözdüm
- Kalıp: `s1+s2 == s2+s1` ise ortak parça var, uzunluğu gcd(n, m)
- Karmaşıklık (v2): Zaman O(n+m), Alan O(n+m)

## İlk çözümdeki hatalar
- Öklid döngüsünde bölünen sayı güncellenmedi: hep `max % kalan` hesaplandı. Örnekler geçti ama (12, 7) uzunluklarında 1 yerine 2 döndü (`"aa"`).

## v1 → v2
- `str1.repeat(m).equals(str2.repeat(n))` yerine `(str1+str2).equals(str2+str1)`: O(n·m) → O(n+m) zaman ve alan.
- 4 değişkenli while döngüsü yerine özyinelemeli `gcd(a, b)`: `b == 0` ise `a`, değilse `gcd(b, a % b)`.
- `Math.max` / `Math.min` gereksiz: a < b ise ilk adımda `a % b = a` olur, sayılar kendiliğinden yer değiştirir.

## Ders
- Örnekleri geçmek yetmez, kendi edge case'ini dene.
- Öklid'i ezbere bil: `gcd(a, b) = b == 0 ? a : gcd(b, a % b)`.
- Özyinelemede önce durma koşulunu yaz.
- Java'da metot adları küçük harfle başlar (`gcd`, `GCD` değil).

## Tekrar
- 2026-12-01: planlandı

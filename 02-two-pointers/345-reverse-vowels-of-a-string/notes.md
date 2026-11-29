# 345. Reverse Vowels of a String

- Link: https://leetcode.com/problems/reverse-vowels-of-a-string/
- Tarih: 2026-11-29
- Konu: Two Pointers (LeetCode 75, NeetCode 150'de yok)
- Durum: İpucuyla çözdüm
- Kalıp: İki uçtan gel; sesli harf bulan işaretçi bekler, bulamayan ilerler; ikisi de sesliyse takas et ve ikisini de içeri kaydır
- Karmaşıklık (v2): Zaman O(n), Alan O(n) (sadece `char[]` kopyası; Java'da String değişmez olduğu için zorunlu, ek yapı yok)

## İlk çözümdeki hatalar
- `Char[]` → `char[]`; `indexOf` int döndürür, `if` içinde `!= -1` ile kontrol edilmeli.
- `ints.add()` boş bırakıldı, `ints.add(i))` fazla parantez.
- `return String(sarray)` → `new String(sarray)`.
- Fikir (indeksleri listeye topla, listeyi iki uçtan takasla) baştan doğruydu; `size()/2` sınırı doğru bulundu.

## v1 → v2
- İndeks listesi kaldırıldı, doğrudan `char[]` üzerinde iki işaretçi → ek liste ve Integer unboxing yok.
- v2 sırasındaki hatalar:
  - `s.length` → String'de `s.length()` (parantezsiz `.length` sadece dizilerde).
  - `sp = s.length()` dizinin dışında → `s.length() - 1`.
  - Sağ işaretçi `sp++` ile ilerletildi → `sp--`.
  - `!= -1` ile `>= 0` aynı anlam: "sesli değil" için `== -1` / `< 0`.
  - Ters işaretçi ilerletildi: sesli harfi bulan işaretçi beklemeli, bulamayan ilerlemeli.
  - Her dalda iki taraf birden kontrol edildi → "ikisi de sesli değil" hiçbir dala düşmedi, işaretçiler takıldı (`"baeb"`).
  - Döngü `for (i < length)` / `length/2` → işaretçilerle ilgisiz sayaç; ya geri takas (`"aA"`) ya da yetersiz tur (`"baeb"`).
  - `while (fp != sp)` → çift mesafede işaretçiler birbirini geçer, `ArrayIndexOutOfBounds`. Doğrusu `fp < sp` (`<=` de doğru, fazladan bir tur döner).
- İyileştirilebilir: son `else if` her zaman doğru → düz `else`; `fp <= sp` → `fp < sp`.

## Ders
- İki uçtan simetrik işlem → two pointers; mülakatçı ara listeyi görünce "ekstra alan olmadan?" diye sorar.
- İşaretçiler değişken hızla ilerliyorsa tur sayısı önceden bilinmez: `for` sayacı değil, `while (left < right)`.
- Durma koşulunda `!=` değil `<` kullan: iki işaretçi aynı anda adım atınca birbirinin yanından geçebilir.
- Her dalda tek tarafa bak (sol sesli değil → sol++, değilse sağ sesli değil → sağ--, değilse takas) → tüm durumlar kendiliğinden kapsanır.
- Örnek testlerin geçmesi yetmez: çift uzunluk (`"aA"`), kenarda sessiz harf (`"baeb"`), sesli harfsiz string dene.

## Tekrar
- 2026-12-02: planlandı

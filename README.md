# LeetCode – Java

NeetCode 150 roadmap'ini Java ile çözüyorum. Her soru için ilk çözümüm (`Solution_v1.java`), iyileştirilmiş hali (`Solution_v2.java`) ve notlarım (`notes.md`) ayrı klasörde.

| Tarih | Soru | Konu | Durum | Kalıp |
| --- | --- | --- | --- | --- |
| 2026-11-29 | [334. Increasing Triplet Subsequence](15-greedy/334-increasing-triplet-subsequence) | Greedy | İpucuyla çözdüm | İki aday tut (en küçük, önünde küçüğü olan en küçük); ikisinden de büyük gelen üçlüyü tamamlar |
| 2026-11-29 | [238. Product of Array Except Self](01-arrays-hashing/238-product-of-array-except-self) | Arrays & Hashing | Birlikte çözdük | i hariç çarpım = sol çarpım × sağ çarpım; solu soldan sağa, sağı sağdan sola biriktir |
| 2026-11-29 | [151. Reverse Words in a String](01-arrays-hashing/151-reverse-words-in-a-string) | Arrays & Strings | Kendim çözdüm | Sondan gez; boşlukları atla, kelimenin sonunu işaretle, başına kadar geri git, StringBuilder'a ekle |
| 2026-11-29 | [345. Reverse Vowels of a String](02-two-pointers/345-reverse-vowels-of-a-string) | Two Pointers | İpucuyla çözdüm | İki uçtan gel; sesli bulan bekler, bulamayan ilerler; ikisi de sesliyse takas |
| 2026-11-28 | [605. Can Place Flowers](15-greedy/605-can-place-flowers) | Greedy | İpucuyla çözdüm | Soldan sağa git, saksı ve iki komşusu boşsa hemen dik ve işaretle |
| 2026-11-28 | [1431. Kids With the Greatest Number of Candies](01-arrays-hashing/1431-kids-with-the-greatest-number-of-candies) | Arrays & Hashing | Kendim çözdüm | İki geçiş: önce max bul, sonra her elemanı onunla karşılaştır |
| 2026-11-28 | [1071. Greatest Common Divisor of Strings](17-math-geometry/1071-greatest-common-divisor-of-strings) | Math & Geometry | İpucuyla çözdüm | s1+s2 == s2+s1 ise ortak parça var, uzunluğu gcd(n, m) |
| 2026-11-28 | [1768. Merge Strings Alternately](02-two-pointers/1768-merge-strings-alternately) | Two Pointers | Kendim çözdüm | İki diziyi aynı anda gez, biri bitince kalanı ekle |

# Randomized Algorithms Project

## Monte Carlo ve Las Vegas Yaklaşımlarının Karşılaştırılması

Bu proje kapsamında randomized algorithms konusu incelenmiştir.
Projede Monte Carlo ve Las Vegas algoritmaları Java programlama dili kullanılarak uygulanmıştır.

Amaç, rastgeleliğin:

* çalışma süresi üzerindeki etkisini
* doğruluk oranı üzerindeki etkisini
  deneysel olarak analiz etmektir.

---

# Proje İçeriği

Projede:

* Büyük boyutlu rastgele veri seti oluşturulmuştur
* Monte Carlo algoritması uygulanmıştır
* Las Vegas algoritması uygulanmıştır
* Teorik analiz yapılmıştır
* Deneysel sonuçlar karşılaştırılmıştır
* Standart sapma hesaplanmıştır

---

# Kullanılan Teknolojiler

* Java
* IntelliJ IDEA
* Java Random Class

---

# Veri Seti

Veri boyutu:

n = 100000

Özel eleman koşulu:

x % 7 == 3

Seed değeri olarak öğrenci numarası kullanılmıştır.

---

# Monte Carlo Yaklaşımı

Monte Carlo algoritması belirli iterasyon sayısı ile çalışmaktadır.

Özellikleri:

* hızlı çalışma
* yaklaşık sonuç
* hata olasılığı

Kullanılan formül:

P(error) = (1 - p)^k

---

# Las Vegas Yaklaşımı

Las Vegas algoritması hedef elemanı bulana kadar çalışmaktadır.

Özellikleri:

* %100 doğru sonuç
* değişken çalışma süresi

Kullanılan formül:

E[X] = 1 / p

---

# Deneysel Sonuçlar

Monte Carlo:

* Ortalama çalışma süresi: 0.005 ms
* Ortalama hata: 0.038

Las Vegas:

* Ortalama çalışma süresi: 0.0007 ms
* Ortalama adım sayısı: 6.34
* Standart sapma: 5.27

---

# Proje Dosyaları

* RandomizedAnalysis.java
* Presentation
* Report
* Video Presentation

---

# Çalıştırma

Compile:

```bash
javac RandomizedAnalysis.java
```

Run:

```bash
java RandomizedAnalysis
```

---

# Sonuç

Bu proje sayesinde Monte Carlo ve Las Vegas randomized algoritmalarının:

* avantajları
* dezavantajları
* çalışma davranışları
  karşılaştırılmıştır.

Monte Carlo daha hızlı çalışırken hata yapabilmektedir.
Las Vegas ise her zaman doğru sonuç üretmektedir ancak çalışma süresi değişkendir.

---

#

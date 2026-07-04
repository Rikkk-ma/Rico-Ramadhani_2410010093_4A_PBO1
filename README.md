# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi sederhana sistem penjualan **Warung Makan Selera Malam Cak Mul** menggunakan bahasa pemrograman Java sebagai tugas akhir mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini digunakan untuk melakukan transaksi penjualan makanan dan minuman pada Warung Makan Selera Malam Cak Mul. Pengguna dapat memilih menu lalapan maupun minuman, memasukkan jumlah pesanan, menghitung total pembayaran, melakukan pembayaran, serta mencetak struk transaksi.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam Pemrograman Berorientasi Objek (PBO) seperti **Class, Object, Atribut, Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Polymorphism (Method Overriding), Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.**

---

# Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep PBO yang digunakan.

## 1. Class

Class merupakan blueprint atau cetakan untuk membuat object.

Pada proyek ini terdapat beberapa class yaitu:

- Menu
- Makanan
- Minuman
- Kasir
- Transaksi
- Main

```java
public class Menu {

}

public class Makanan extends Menu {

}

public class Minuman extends Menu {

}

public class Kasir {

}

public class Transaksi {

}

public class Main {

}
```

---

## 2. Object

Object merupakan hasil pembuatan dari class.

Pada class Main dibuat beberapa object.

```java
Scanner input = new Scanner(System.in);

Kasir kasir = new Kasir(
        "Rico",
        "WARUNG MAKAN SELERA MALAM CAK MUL");

Transaksi transaksi = new Transaksi();
```

Kemudian dibuat object array untuk menyimpan daftar menu.

```java
Makanan[] makanan = {

    new Makanan("M01","Lalapan Ayam",20000,"Lalapan"),
    new Makanan("M02","Lalapan Bebek",40000,"Lalapan"),
    ...
};

Minuman[] minuman = {

    new Minuman("MN01","Es Teh",5000,"Minuman"),
    ...
};
```

---

## 3. Atribut

Atribut merupakan variabel yang dimiliki oleh sebuah class.

Pada class Menu.

```java
private String kodeMenu;
private String namaMenu;
private int harga;
```

Pada class Makanan.

```java
private String kategori;
```

Pada class Minuman.

```java
private String kategori;
```

Pada class Kasir.

```java
private String namaKasir;
private String namaWarung;
```

Pada class Transaksi.

```java
private Menu[] daftarMenu = new Menu[100];
private int[] jumlahPesanan = new int[100];
private int jumlahData = 0;
```

---

## 4. Constructor

Constructor digunakan untuk menginisialisasi object ketika object dibuat.

Constructor pada class Menu.

```java
public Menu(String kodeMenu, String namaMenu, int harga) {
    this.kodeMenu = kodeMenu;
    this.namaMenu = namaMenu;
    this.harga = harga;
}
```

Constructor pada class Makanan.

```java
public Makanan(String kodeMenu,
               String namaMenu,
               int harga,
               String kategori) {

    super(kodeMenu, namaMenu, harga);
    this.kategori = kategori;

}
```

Constructor pada class Minuman.

```java
public Minuman(String kodeMenu,
               String namaMenu,
               int harga,
               String kategori) {

    super(kodeMenu, namaMenu, harga);
    this.kategori = kategori;

}
```

Constructor pada class Kasir.

```java
public Kasir(String namaKasir,
             String namaWarung) {

    this.namaKasir = namaKasir;
    this.namaWarung = namaWarung;

}
```

Constructor pada class Transaksi tidak dibuat secara khusus sehingga menggunakan constructor bawaan Java.

## Usulan Nilai

| No | Materi | Nilai |
| :-: | ---------------- | :---: |
| 1 | Class | 5 |
| 2 | Object | 5 |
| 3 | Atribut | 5 |
| 4 | Constructor | 5 |
| 5 | Mutator | 5 |
| 6 | Accessor | 5 |
| 7 | Encapsulation | 5 |
| 8 | Inheritance | 5 |
| 9 | Polymorphism | 10 |
| 10 | Seleksi | 5 |
| 11 | Perulangan | 5 |
| 12 | IO Sederhana | 10 |
| 13 | Array | 15 |
| 14 | Error Handling | 15 |
| | **TOTAL** | **100** |

## Pembuat

Nama : Rico Ramadhani

NPM : 2410010093

Program : Sistem Penjualan Warung Makan Selera Malam Cak Mul

Mata Kuliah : Pemrograman Berbasis Objek 1
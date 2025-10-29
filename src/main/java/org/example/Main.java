package org.example;

import java.util.Scanner;

/**
 * Record yang merepresentasikan data penumpang.
 *
 * <p>Record ini digunakan untuk menyimpan nama penumpang secara immutable.
 * Karena menggunakan fitur record, getter otomatis tersedia dengan nama field.
 * </p>
 *
 * @param name nama penumpang
 */

record Passenger(String name) {
}

/**
 * Kelas {@code Flight} merepresentasikan data penerbangan dan harga tiket.
 * <p>
 * Kelas ini menentukan harga tiket berdasarkan tujuan penerbangan yang dimasukkan.
 * </p>
 */

class Flight {
    private final String destination;
    private final double price;

    /**
     * Konstruktor untuk membuat objek {@code Flight}.
     *
     * @param destination nama kota tujuan penerbangan
     */

    public Flight(String destination) {
        this.destination = destination;
        this.price = determinePrice(destination);
    }

    /**
     * Method privat untuk menentukan harga tiket berdasarkan tujuan.
     * <p>
     * Harga ditentukan menggunakan ekspresi {@code switch}.
     * </p>
     *
     * @param destination tujuan penerbangan
     * @return harga tiket sesuai tujuan, atau 0 jika tujuan tidak dikenal
     */

    private double determinePrice(String destination) {
        return switch (destination.toLowerCase()) {
            case "jakarta" -> 1200000;
            case "bali" -> 1500000;
            case "surabaya" -> 1000000;
            default -> 0;
        };
    }

    /**
     * Mengambil nama kota tujuan penerbangan.
     *
     * @return nama kota tujuan
     */

    public String getDestination() {
        return destination;
    }

    /**
     * Mengambil harga tiket penerbangan.
     *
     * @return harga tiket
     */

    public double getPrice() {
        return price;
    }
}

/**
 * Kelas {@code BookingSystem} digunakan untuk melakukan proses pemesanan tiket.
 * <p>
 * Kelas ini menghitung total harga tiket dan menampilkan detail pemesanan ke layar.
 * </p>
 */

class BookingSystem {
    private final Passenger passenger;
    private final Flight flight;
    private final int ticketCount;

    /**
     * Konstruktor untuk membuat objek {@code BookingSystem}.
     *
     * @param passenger   objek {@code Passenger} berisi data penumpang
     * @param flight      objek {@code Flight} berisi data penerbangan
     * @param ticketCount jumlah tiket yang dipesan
     */

    public BookingSystem(Passenger passenger, Flight flight, int ticketCount) {
        this.passenger = passenger;
        this.flight = flight;
        this.ticketCount = ticketCount;
    }

    /**
     * Menghitung total harga tiket berdasarkan jumlah tiket dan harga per tiket.
     *
     * @return total harga tiket
     */

    public double calculateTotalPrice() {
        return flight.getPrice() * ticketCount;
    }

    /**
     * Menampilkan detail pemesanan tiket ke layar konsol.
     * <p>
     * Menampilkan informasi nama penumpang, tujuan, jumlah tiket,
     * harga per tiket, dan total pembayaran.
     * </p>
     */


    public void printBookingDetails() {
        System.out.println("\n=== Detail Pemesanan Tiket ===");
        System.out.println("Nama Penumpang: " + passenger.name());
        System.out.println("Tujuan: " + flight.getDestination());
        System.out.println("Jumlah Tiket: " + ticketCount);
        System.out.println("Harga per Tiket: Rp " + flight.getPrice());
        System.out.println("Total Bayar: Rp " + calculateTotalPrice());
    }
    /**
     * Kelas {@code Main} berisi method utama untuk menjalankan program pemesanan tiket.
     */

    public static class Main {
        /**
         * Method utama yang menjalankan sistem pemesanan tiket pesawat.
         * <p>
         * Program akan meminta input dari pengguna berupa nama penumpang,
         * tujuan penerbangan, dan jumlah tiket, lalu menampilkan nota pemesanan.
         * </p>
         *
         * @param args argumen baris perintah (tidak digunakan)
         */
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("=== Sistem Pemesanan Tiket Pesawat ===");
            System.out.print("Masukkan nama penumpang: ");
            String name = scanner.nextLine();

            System.out.print("Masukkan tujuan (Jakarta/Bali/Surabaya): ");
            String destination = scanner.nextLine();

            System.out.print("Masukkan jumlah tiket: ");
            int ticketCount = scanner.nextInt();
            System.out.println("terimakasih");
            Flight flight = new Flight(destination);
            if (flight.getPrice() == 0) {
                System.out.println("Tujuan tidak tersedia!");
                return;

            }

            Passenger passenger = new Passenger(name);
            BookingSystem booking = new BookingSystem(passenger, flight, ticketCount);
            booking.printBookingDetails();

            scanner.close();
        }
    }
}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Graph g = new Graph();

        g.tambahLokasi("Stasiun Kota Baru");
        g.tambahLokasi("Alun-Alun Kota Malang");
        g.tambahLokasi("Kayutangan Heritage");
        g.tambahLokasi("Balai Kota Malang");
        g.tambahLokasi("Museum Brawijaya");
        g.tambahLokasi("Matos");
        g.tambahLokasi("Universitas Brawijaya");
        g.tambahLokasi("Tuban");

        g.tambahJalur("Stasiun Kota Baru", "Alun-Alun Kota Malang", 2, 5);
        g.tambahJalur("Alun-Alun Kota Malang", "Kayutangan Heritage", 1, 5);
        g.tambahJalur("Kayutangan Heritage", "Balai Kota Malang", 1, 3);
        g.tambahJalur("Balai Kota Malang", "Museum Brawijaya", 4, 10);
        g.tambahJalur("Stasiun Kota Baru", "Museum Brawijaya", 6, 20);
        g.tambahJalur("Museum Brawijaya", "Matos", 4, 10);
        g.tambahJalur("Matos", "Universitas Brawijaya", 3, 10);
        g.tambahJalur("Balai Kota Malang", "Universitas Brawijaya", 12, 35);

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan titik asal: ");
        String asal = sc.nextLine();

        System.out.print("Masukkan titik tujuan: ");
        String tujuan = sc.nextLine();

        System.out.println("\n---Hasil---");

        // Cek bisa pergi
        boolean bisa = g.bisaPergi(asal, tujuan);
        System.out.println("Dari " + asal + " menuju " + tujuan + ": "
                + (bisa ? "Dapat dijangkau" : "Tidak dapat dijangkau (BFS)"));

        if (!bisa) {
            System.out.println("jalur tidak dapat dijangkau");
            return;
        }

        // BFS Detail
        BFSResult bfs = g.bfs(asal, tujuan);
        System.out.println("\nMenggunakan BFS:");
        System.out.println("Total jarak: " + bfs.totalJarak + " km");
        System.out.println("Total waktu: " + bfs.totalWaktu + " menit");
        System.out.print("Jalur: ");
        for (Node n : bfs.path)
            System.out.print(n + ", ");

        // DFS Detail
        DFSResult dfs = g.dfs(asal, tujuan);
        System.out.println("\n\nMenggunakan DFS:");
        System.out.println("Total jarak: " + dfs.totalJarak + " km");
        System.out.println("Total waktu: " + dfs.totalWaktu + " menit");
        System.out.print("Jalur: ");
        for (Node n : dfs.path)
            System.out.print(n + ", ");

        // Dijkstra (jalur terpendek)
        Dijkstra.Result dj = g.jalurTerpendek(asal, tujuan);

        System.out.println("\n\nMenggunakan Dijkstra (jalur terpendek):");

        if (!dj.reachable) {
            System.out.println("Jalur tidak dapat dijangkau");
        } else {
            System.out.println("Total jarak: " + dj.totalJarak + " km");
            System.out.println("Total waktu: " + dj.totalWaktu + " menit");
            System.out.print("Jalur: ");
            for (Node n : dj.path) {
                System.out.print(n + ", ");
            }
        }

    }
}

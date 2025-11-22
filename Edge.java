public class Edge {
    private Node destination;
    private double jarak;
    private double waktu;

    public Edge(Node destination, double jarak, double waktu) {
        this.destination = destination;
        this.jarak = jarak;
        this.waktu = waktu;
    }

    public Node getDestination() {
        return destination;
    }

    public double getJarak() {
        return jarak;
    }

    public double getWaktu() {
        return waktu;
    }
}

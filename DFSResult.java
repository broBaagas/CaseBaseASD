import java.util.List;

public class DFSResult {
    public boolean reachable;
    public double totalJarak;
    public double totalWaktu;
    public List<Node> path;

    public DFSResult(boolean reachable, double totalJarak, double totalWaktu, List<Node> path) {
        this.reachable = reachable;
        this.totalJarak = totalJarak;
        this.totalWaktu = totalWaktu;
        this.path = path;
    }
}

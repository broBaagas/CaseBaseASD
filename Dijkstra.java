import java.util.*;

public class Dijkstra {

    public static class Result {
        public boolean reachable;
        public double totalJarak;
        public double totalWaktu;
        public List<Node> path;

        public Result(boolean reachable, double totalJarak, double totalWaktu, List<Node> path) {
            this.reachable = reachable;
            this.totalJarak = totalJarak;
            this.totalWaktu = totalWaktu;
            this.path = path;
        }
    }

    public static Result shortestPath(Map<Node, List<Edge>> graph, Node start, Node goal) {

        Map<Node, Double> dist = new HashMap<>();
        Map<Node, Double> time = new HashMap<>();
        Map<Node, Node> parent = new HashMap<>();

        for (Node n : graph.keySet()) {
            dist.put(n, Double.MAX_VALUE);
            time.put(n, Double.MAX_VALUE);
        }

        dist.put(start, 0.0);
        time.put(start, 0.0);

        PriorityQueue<Node> pq = new PriorityQueue<>(
                Comparator.comparingDouble(dist::get)
        );

        pq.add(start);

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            if (curr.equals(goal)) break;

            for (Edge e : graph.get(curr)) {
                Node next = e.getDestination();
                double newDist = dist.get(curr) + e.getJarak();

                if (newDist < dist.get(next)) {
                    dist.put(next, newDist);
                    time.put(next, time.get(curr) + e.getWaktu());
                    parent.put(next, curr);
                    pq.add(next);
                }
            }
        }

        if (!parent.containsKey(goal)) {
            return new Result(false, 0, 0, null);
        }

        List<Node> path = new ArrayList<>();
        Node node = goal;

        while (node != null) {
            path.add(node);
            node = parent.get(node);
        }

        Collections.reverse(path);

        return new Result(true, dist.get(goal), time.get(goal), path);
    }
}

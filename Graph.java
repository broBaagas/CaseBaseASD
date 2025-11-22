import java.util.*;

public class Graph {

    private Map<Node, List<Edge>> adjList = new HashMap<>();

    public void tambahLokasi(String name) {
        adjList.putIfAbsent(new Node(name), new ArrayList<>());
    }

    public void tambahJalur(String a, String b, double jarak, double waktu) {
        Node A = getNode(a);
        Node B = getNode(b);

        if (A == null || B == null) {
            System.out.println("Lokasi belum dibuat!");
            return;
        }

        adjList.get(A).add(new Edge(B, jarak, waktu));
        adjList.get(B).add(new Edge(A, jarak, waktu));
    }

    private Node getNode(String name) {
        for (Node n : adjList.keySet()) {
            if (n.getName().equalsIgnoreCase(name))
                return n;
        }
        return null;
    }

    public boolean bisaPergi(String a, String b) {
        Node start = getNode(a);
        Node goal = getNode(b);

        if (start == null || goal == null)
            return false;

        Set<Node> visited = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();

        queue.add(start);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            if (curr.equals(goal))
                return true;

            visited.add(curr);

            for (Edge e : adjList.get(curr)) {
                if (!visited.contains(e.getDestination())) {
                    queue.add(e.getDestination());
                }
            }
        }
        return false;
    }

    public BFSResult bfs(String a, String b) {
        Node start = getNode(a);
        Node goal = getNode(b);

        if (start == null || goal == null) {
            return new BFSResult(false, 0, 0, null);
        }

        Map<Node, Node> parent = new HashMap<>();
        Map<Node, Double> jarak = new HashMap<>();
        Map<Node, Double> waktu = new HashMap<>();

        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();

        for (Node n : adjList.keySet()) {
            jarak.put(n, Double.MAX_VALUE);
            waktu.put(n, Double.MAX_VALUE);
        }

        jarak.put(start, 0.0);
        waktu.put(start, 0.0);

        queue.add(start);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            visited.add(curr);

            if (curr.equals(goal))
                break;

            for (Edge e : adjList.get(curr)) {
                Node next = e.getDestination();
                if (!visited.contains(next)) {
                    if (jarak.get(next) == Double.MAX_VALUE) {
                        jarak.put(next, jarak.get(curr) + e.getJarak());
                        waktu.put(next, waktu.get(curr) + e.getWaktu());
                        parent.put(next, curr);
                        queue.add(next);
                    }
                }
            }
        }

        if (!parent.containsKey(goal)) {
            return new BFSResult(false, 0, 0, null);
        }

        List<Node> path = new ArrayList<>();
        Node temp = goal;

        while (temp != null) {
            path.add(temp);
            temp = parent.get(temp);
        }

        Collections.reverse(path);

        return new BFSResult(true, jarak.get(goal), waktu.get(goal), path);
    }

    public DFSResult dfs(String from, String to) {
        Node start = getNode(from);
        Node goal = getNode(to);

        List<Node> path = new ArrayList<>();
        Set<Node> visited = new HashSet<>();

        DFSResult result = dfsHelper(start, goal, visited, path, 0, 0);

        return result;
    }

    private DFSResult dfsHelper(Node curr, Node goal, Set<Node> visited,
            List<Node> path, double jarak, double waktu) {

        visited.add(curr);
        path.add(curr);

        if (curr.equals(goal)) {
            return new DFSResult(true, jarak, waktu, new ArrayList<>(path));
        }

        for (Edge e : adjList.get(curr)) {
            if (!visited.contains(e.getDestination())) {
                DFSResult res = dfsHelper(
                        e.getDestination(), goal, visited, path,
                        jarak + e.getJarak(), waktu + e.getWaktu());
                if (res.reachable)
                    return res;
            }
        }

        path.remove(path.size() - 1);
        return new DFSResult(false, 0, 0, null);
    }

    public Dijkstra.Result jalurTerpendek(String a, String b) {
        Node start = null, goal = null;

        for (Node n : adjList.keySet()) {
            if (n.getName().equalsIgnoreCase(a))
                start = n;
            if (n.getName().equalsIgnoreCase(b))
                goal = n;
        }

        if (start == null || goal == null) {
            return new Dijkstra.Result(false, 0, 0, null);
        }

        return Dijkstra.shortestPath(adjList, start, goal);
    }

}

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class Person {
    private String name;
    private Set<Person> connections;

    public Person(String name) {
        this.name = name;
        this.connections = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public Set<Person> getConnections() {
        return connections;
    }

    public void addConnection(Person person) {
        connections.add(person);
        person.connections.add(this); // Make connection bidirectional
    }
}

class NetworkAnalyzer {
    public Map<Integer, Set<Person>> findConnectionLevels(Person startPerson) {
        Map<Integer, Set<Person>> connectionLevels = new HashMap<>();
        Set<Person> visited = new HashSet<>();
        Queue<Person> queue = new LinkedList<>();
        Map<Person, Integer> levels = new HashMap<>();

        // Initialize with start person
        queue.offer(startPerson);
        visited.add(startPerson);
        levels.put(startPerson, 0);

        while (!queue.isEmpty()) {
            Person current = queue.poll();
            int currentLevel = levels.get(current);

            // Skip the start person when adding to connection levels
            if (currentLevel > 0) {
                connectionLevels
                    .computeIfAbsent(currentLevel, (k) -> new HashSet<>())
                    .add(current);
            }

            // Process all connections of current person
            for (Person connection : current.getConnections()) {
                if (!visited.contains(connection)) {
                    visited.add(connection);
                    queue.offer(connection);
                    levels.put(connection, currentLevel + 1);
                }
            }
        }

        return connectionLevels;
    }


    
}

public class LinkedInConnections {
    public static void main(String[] args) {
        // Create sample network
        Person alice = new Person("Alice");
        Person bob = new Person("Bob");
        Person charlie = new Person("Charlie");
        Person david = new Person("David");
        Person eve = new Person("Eve");
        Person frank = new Person("Frank");
        Person grace = new Person("Grace");

        // Create connections
        alice.addConnection(bob);     // Bob is 1st level to Alice
        alice.addConnection(charlie); // Charlie is 1st level to Alice
        bob.addConnection(david);     // David is 2nd level to Alice
        bob.addConnection(eve);       // Eve is 2nd level to Alice
        david.addConnection(frank);   // Frank is 3rd level to Alice
        eve.addConnection(grace);     // Grace is 3rd level to Alice

        // Analyze network
        var analyzer = new NetworkAnalyzer();
        var connectionLevels = analyzer.findConnectionLevels(alice);

        // Print results
        for (var entry : connectionLevels.entrySet()) {
            System.out.printf("%d-level connections for Alice:%n", entry.getKey());
            for (Person person : entry.getValue()) {
                System.out.println("- " + person.getName());
            }
            System.out.println();
        }
    }
}
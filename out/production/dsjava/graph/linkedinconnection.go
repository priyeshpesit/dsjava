package main

import (
	"fmt"
)

// Person represents a person with connections in the network
type Person struct {
	Name        string
	Connections map[*Person]struct{}
	Address     []string
}

// NewPerson creates a new Person
func NewPerson(name string) *Person {
	return &Person{
		Name:        name,
		Connections: make(map[*Person]struct{}),
		Address:     []string{},
	}
}

// AddConnection adds a bidirectional connection between two people
func (p *Person) AddConnection(person *Person) {
	p.Connections[person] = struct{}{}
	person.Connections[p] = struct{}{}
}

// NetworkAnalyzer finds connection levels
type NetworkAnalyzer struct{}

// FindConnectionLevels analyzes the network starting from a person
func (na *NetworkAnalyzer) FindConnectionLevels(startPerson *Person) map[int]map[*Person]struct{} {
	connectionLevels := make(map[int]map[*Person]struct{})
	visited := make(map[*Person]bool)
	queue := []*Person{startPerson}
	levels := make(map[*Person]int)

	visited[startPerson] = true
	levels[startPerson] = 0

	for len(queue) > 0 {
		current := queue[0]
		queue = queue[1:]
		currentLevel := levels[current]

		// Skip the start person when adding to connection levels
		if currentLevel > 0 {
			if _, exists := connectionLevels[currentLevel]; !exists {
				connectionLevels[currentLevel] = make(map[*Person]struct{})
			}
			connectionLevels[currentLevel][current] = struct{}{}
		}

		// Process all connections of current person
		for connection := range current.Connections {
			if !visited[connection] {
				visited[connection] = true
				queue = append(queue, connection)
				levels[connection] = currentLevel + 1
			}
		}
	}

	return connectionLevels
}

func main() {
	// Create sample network
	alice := NewPerson("Alice")
	bob := NewPerson("Bob")
	charlie := NewPerson("Charlie")
	david := NewPerson("David")
	eve := NewPerson("Eve")
	frank := NewPerson("Frank")
	grace := NewPerson("Grace")

	// Create connections
	alice.AddConnection(bob)     // Bob is 1st level to Alice
	alice.AddConnection(charlie) // Charlie is 1st level to Alice
	bob.AddConnection(david)     // David is 2nd level to Alice
	bob.AddConnection(eve)       // Eve is 2nd level to Alice
	david.AddConnection(frank)   // Frank is 3rd level to Alice
	eve.AddConnection(grace)     // Grace is 3rd level to Alice

	// Analyze network
	analyzer := &NetworkAnalyzer{}
	connectionLevels := analyzer.FindConnectionLevels(alice)

	// Print results
	for level, persons := range connectionLevels {
		fmt.Printf("%d-level connections for Alice:\n", level)
		for person := range persons {
			fmt.Println("-", person.Name)
		}
		fmt.Println()
	}
}

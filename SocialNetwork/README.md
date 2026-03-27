# Social Network

A Java console application that simulates a social network using a graph data structure, loaded from text files. Users can query and manage friendships through a menu-driven interface.

## What It Does

On startup the program presents a menu. The user loads a network from two files: `friend.txt` (friendship pairs as index pairs) and `index.txt` (user IDs mapped to names). Once loaded, the following operations are available:

- **Load files** - build the graph from the two data files
- **See friends** - list all direct friends of a given person
- **Friends of friends** - list second-degree connections
- **Friends in common** - find mutual friends between two people
- **Delete a friend** - remove a person and their edges from the network
- **Most popular** - display each user ranked by number of connections

## Core Concepts Practiced

- **Graph data structure** - using an adjacency matrix to represent an undirected graph
- **Undirected edges** - adding edges in both directions to represent mutual friendships
- **Graph traversal** - walking neighbor arrays to find connections and second-degree links
- **File I/O** - parsing structured friend and index data from text files
- **Menu-driven programs** - a do-while loop with a switch statement for repeated user interaction
- **Exception handling** - catching `FileNotFoundException` for missing data files
- **Boolean marking arrays** - tracking visited nodes to avoid duplicate output during traversal

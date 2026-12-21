# Agricultural Harvest Registry

Developed for **UiTM CSC508 Data Structures, Assignment 2, Case 9**.

## Project overview

The Agricultural Harvest Registry is a Java command-line application for recording and looking up crop harvest batches. Each record contains a unique batch ID, a crop name, and a weight in kilograms. The registry lets users find a known batch, list batches in ID order, or retrieve records within an ID range.

The application uses a **binary search tree (BST)** keyed by batch ID. At each node, an ID comparison determines which branch can contain the requested batch. The same ordering lets the registry list records from smallest to largest and skip branches that fall outside a requested range.

## Features

| Option | Menu operation | Assignment scope | What it does |
| --- | --- | --- | --- |
| `1` | Insert batch | Compulsory | Adds a batch with a unique ID, crop name, and weight. |
| `2` | Search with path | Compulsory | Looks up a batch by ID and displays the IDs visited, including when the search ends without a match. |
| `3` | List all batches | Compulsory | Lists all records in ascending batch ID order. |
| `4` | Count batches | Compulsory | Reports the total number of batches. |
| `5` | Find ID range | Compulsory | Lists batches between the minimum and maximum IDs, inclusive, in ascending order. |
| `6` | Tree height | Additional recursive operation | Reports the number of levels on the longest path from the root to a leaf. |
| `7` | Count leaves | Additional recursive operation | Counts nodes with no children. |
| `8` | Batch depth | Additional recursive operation | Reports how many edges separate a batch from the root. The root has depth `0`. |

Enter `0` to exit.

### Input validation

- **Batch ID** must be a positive integer within Java's `int` range.
- **Crop name** must contain letters. Spaces are allowed between words, and the application trims whitespace from both ends. Digits and punctuation are rejected.
- **Weight** must be a positive, finite number in kilograms.
- **ID range** accepts a minimum ID that is less than or equal to the maximum ID. A reversed range returns an error and brings the user back to the menu.
- **Duplicate IDs** are rejected during insertion. The tree retains the original batch.

For an invalid ID, crop name, or weight, the application prompts for that field again.

## Technologies and concepts

| Technology or concept | Role in the project |
| --- | --- |
| Java | Implements the application with the standard library. The IntelliJ IDEA project is configured for Temurin JDK 25. |
| IntelliJ IDEA | Provides the project configuration and a way to run the application. |
| Object-oriented programming (OOP) | Separates console interaction, harvest records, tree nodes, and tree operations into four classes. |
| Binary search tree (BST) | Organizes records by batch ID. |
| Recursion | Processes a child node or subtree using the same logic until a stopping condition is reached. |
| Java `Scanner` | Reads each line of user input from the console. |

## Project structure

```text
agriculture-harvest-registry/
├── .idea/
│   ├── .gitignore
│   ├── misc.xml
│   ├── modules.xml
│   └── vcs.xml
├── src/
│   ├── Main.java
│   ├── HarvestBatch.java
│   ├── Node.java
│   └── HarvestTree.java
├── .gitignore
├── agriculture-harvest-registry.iml
└── README.md
```

| Class | Responsibility |
| --- | --- |
| [`Main.java`](src/Main.java) | Starts the application, loads the sample records, displays the menu, validates console input, and displays results. |
| [`HarvestBatch.java`](src/HarvestBatch.java) | Represents one harvest record. It stores the batch ID, crop name, and weight in private, final fields. |
| [`Node.java`](src/Node.java) | Holds one `HarvestBatch` and references to its left and right child nodes. |
| [`HarvestTree.java`](src/HarvestTree.java) | Owns the root and implements insertion, search, traversal, and tree statistics. |

## System architecture

```mermaid
classDiagram
    Main --> HarvestTree : calls operations
    Main ..> HarvestBatch : creates and displays
    HarvestTree --> Node : holds root
    HarvestTree ..> HarvestBatch : accepts and returns
    Node --> HarvestBatch : stores record
    Node --> Node : links left and right children
```

`Main` handles the console and passes validated values to `HarvestTree`. The tree controls where each batch is stored and how to find it. `Node` supplies the links that form the tree, and `HarvestBatch` holds the data associated with an ID.

## Sample dataset and initial tree

The application inserts these records at startup in the order shown. Batch `50` becomes the root because it is inserted first.

| Batch ID | Crop Name | Weight (kg) |
| --- | --- | --- |
| 50 | Rice | 120.5 |
| 30 | Maize | 85.0 |
| 70 | Mango | 64.0 |
| 20 | Tomato | 40.0 |
| 40 | Okra | 28.0 |
| 60 | Chilli | 32.5 |
| 80 | Papaya | 90.0 |

```mermaid
flowchart TD
    B50["50 Rice (120.5 kg)"] -->|left| B30["30 Maize (85.0 kg)"]
    B50 -->|right| B70["70 Mango (64.0 kg)"]
    B30 -->|left| B20["20 Tomato (40.0 kg)"]
    B30 -->|right| B40["40 Okra (28.0 kg)"]
    B70 -->|left| B60["60 Chilli (32.5 kg)"]
    B70 -->|right| B80["80 Papaya (90.0 kg)"]
```

At every node, smaller IDs belong in the left subtree and larger IDs belong in the right subtree. For example, `40` belongs to the left of `50` and to the right of `30`. The initial tree has seven batches, three levels, and four leaves.

## Algorithms

| Operation | How it works |
| --- | --- |
| Recursive insertion | Start at the root and compare the new ID with the current ID. Follow the left child for a smaller ID or the right child for a larger one. Insert at the first empty position, or stop if the ID already exists. |
| Recursive search with path tracking | Append each visited ID to a `StringBuilder` and follow the branch selected by the ID comparison. Stop when the ID matches or the next child is missing. Searching for `40` visits `50 -> 30 -> 40`. |
| In-order traversal | Visit the left subtree, process the current node, then visit the right subtree. This produces the full list in ascending ID order. |
| Range search | Use the same in-order traversal and include records whose IDs fall within the requested bounds. Skip the left subtree when the current ID is at or below the minimum, and skip the right subtree when it is at or above the maximum. |
| Batch count | Count the current node as `1` and add the counts from both subtrees. An empty subtree contributes `0`. |
| Tree height | Return `1` plus the greater height of the two child subtrees. An empty subtree has height `0`, so a tree with one node has height `1`. |
| Leaf count | Return `1` for a node with no children. For other nodes, add the leaf counts from both subtrees. An empty subtree contributes `0`. |
| Batch depth | Follow the search path from the root and add `1` for each move to a child. Return the number of edges when the ID matches, or report the batch as missing if the search reaches an empty branch. |

### Time complexity

Let `n` be the number of batches, `h` the height of the tree, and `k` the number of batches in a range result.

| Operation | Time |
| --- | --- |
| Insert, search, and batch depth | `O(h)` |
| List all, batch count, tree height, and leaf count | `O(n)` |
| Find ID range | `O(h + k)` |

A balanced tree has `O(log n)` height. This implementation keeps the shape created by insertion, so IDs inserted in increasing or decreasing order can form a chain and push search and insertion to `O(n)` in the worst case. Recursive calls also use up to `O(h)` stack space.

## Getting started

### Prerequisites

- **Temurin JDK 25** to match the project SDK. For terminal use, make sure `java -version` and `javac -version` both report version 25.
- **Git** to clone the repository.
- **IntelliJ IDEA** if you want to run the project from an IDE.

### Clone the repository

```sh
git clone https://github.com/memoskylab/agriculture-harvest-registry.git
cd agriculture-harvest-registry
```

### Run in IntelliJ IDEA

1. Open the cloned `agriculture-harvest-registry` folder in IntelliJ IDEA.
2. In **File → Project Structure → Project**, select Temurin 25 as the project SDK.
3. Open [`src/Main.java`](src/Main.java), click the run icon next to `main`, and select **Run 'Main.main()'**.
4. Enter menu choices in the **Run** console.

### Run from a terminal

Run these commands from the repository root.

```sh
javac -d out src/Main.java src/HarvestBatch.java src/HarvestTree.java src/Node.java
java -cp out Main
```

## Example console output

### Main menu

```text
========================================
     AGRICULTURAL HARVEST REGISTRY
========================================

1. Insert batch
2. Search with path
3. List all batches
4. Count batches
5. Find ID range
6. Tree height
7. Count leaves
8. Batch depth
0. Exit

========================================
Choice >
```

### Insert a new batch

```text
Choice > 1
Batch ID > 45
Crop > Sweet Corn
Weight in kg > 52.5
Batch 45 inserted.
```

### Search for a batch

```text
Choice > 2
Batch ID > 40
Path: 50 -> 30 -> 40
Batch ID: 40
Crop: Okra
Weight: 28.0 kg
```

### Correct an invalid crop name

```text
Choice > 1
Batch ID > 55
Crop > Corn123
Invalid crop. Enter letters and spaces only.
Crop > Corn
Weight in kg > 30
Batch 55 inserted.
```

## Learning outcomes

- Model a record with a Java class, constructor, private fields, getters, and a `toString()` method.
- Use object references to link tree nodes and separate data storage from console interaction.
- Write recursive methods with stopping conditions for an empty branch, a matching ID, or a leaf.
- Use BST ordering to search one branch at a time and in-order traversal to produce sorted results.
- Use `Scanner`, number parsing, and input checks to handle console input and retry invalid entries.
- Distinguish tree height measured in levels from batch depth measured in edges.

## Current limitations and possible future improvements

| Current implementation | Possible future improvement |
| --- | --- |
| The registry runs in memory. Each run starts with the seven sample batches, and added batches are lost on exit. | Add database storage so batches can be saved and loaded across sessions. |
| The BST can become unbalanced as batches are inserted. | Use a self-balancing tree such as an AVL tree to keep search paths short. |
| Users interact with the registry through a text menu. | Add a graphical interface with a batch entry form and a searchable table. |

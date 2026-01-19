# DSA_Basic Codebase Guide for AI Agents

## Project Overview
This is a **Data Structures and Algorithms (DSA) learning repository** with Java implementations organized by topic/algorithm family. It serves as a problem-solving reference and practice collection rather than a production system.

## Repository Structure

**Organization Pattern**: Topic-numbered directories containing individual problem solutions.

```
1_Number_Problems/          # Basic arithmetic, number theory (A01-A19)
2_Printing_Patterns/        # Pattern generation problems
3_Array_problems/           # Array manipulation (sorting, searching, searching)
3.1_array_problems/         # Extended array problems (duplicates, rotation, etc.)
4_String_problems/          # String manipulation and parsing
5_linked_list_problems/     # Linked list operations (single, doubly, circular)
6_Graphs/                   # Graph algorithms (BFS, DFS, shortest path)
7_Tree_data_structure/      # Tree traversals and operations
8_Stack_and_que/            # Stack/Queue implementations and applications
9_Two_pointer/              # Two-pointer technique problems
10_Greedy_algorithm/        # Greedy approach problems
11_Binary_search_tree/      # BST operations (search, insert, delete)
12_DP/                      # Dynamic programming problems
```

## File Naming Conventions

**Problem Files**: 
- Primary pattern: `{PREFIX}_{PROBLEM_DESCRIPTION}.java`
- Prefixes: `A##` (numbered topics), `p##` (Greedy, BST), mixed naming (Linked Lists)
- Examples: `A01_FInd_positive_and_negative_number.java`, `p1_Assign_cookies.java`
- **Note**: Naming is inconsistent (typos like "FInd" exist); preserve existing names when adding related problems

**Subdirectories**: Complex problems stored in folders (e.g., `Delete_middle.java/`, `p10_largest_area_of_rectangle_in_histogram/`)

## Code Style & Patterns

### Class Structure
- **Single-purpose classes**: One algorithm/problem per file
- **No packages**: Most early files lack package declarations; later files use `package p3_Array_problems;` style
- **Helper classes inline**: `TreeNode`, `Solution` classes defined in same file before `main`
- **Static methods**: Preference for static utility methods rather than instance methods

### Method Organization
```java
public class ProblemName {
    // 1. Helper data structures (TreeNode, custom classes)
    // 2. Algorithm implementation (often in nested Solution class or static methods)
    // 3. Main method with example usage and user input
}
```

### Input/Output Patterns
- **Interactive**: Uses `Scanner` for user input (see `p1_Assign_cookies.java`)
- **Hardcoded examples**: `main()` with hardcoded test data, then prints results
- **No formal testing**: No JUnit tests; verification via System.out.println()

## Algorithm Implementation Notes

### Common Patterns
- **Sorting**: Array sorting for preprocessing (Greedy algorithms, BST problems)
- **Two-pointer technique**: Used in array/string problems for optimization
- **Tree traversal**: In-order, pre-order, post-order (recursive implementations)
- **Dynamic programming**: Recursive with memoization patterns emerging in `12_DP/`

### Data Structures
- **Arrays/Lists**: Primary data structure; `Arrays.sort()` used frequently
- **Trees**: `TreeNode` with `int val`, `left`, `right` pointers
- **Custom structures**: Minimal; focus on algorithm logic over abstraction

## When Adding New Problems

1. **Naming**: Follow existing pattern—use `A##_` or `p##_` prefix with descriptive name
2. **Package**: Add `package p{topic}_name;` if file is in organized subdirectory
3. **Structure**: Include `main()` method with at least one runnable example
4. **Algorithm first**: Focus on solution method; input handling is secondary
5. **Comments**: Minimal; code clarity preferred over documentation

## Cross-File Conventions

- **No inter-file dependencies**: Each problem is self-contained
- **No shared utilities**: Repeated code is acceptable (e.g., TreeNode redefined in each tree problem)
- **Imports**: Use `java.util.*` for collections, arrays, scanners

## Key Files to Reference

- [1_Number_Problems/A01_FInd_positive_and_negative_number.java](1_Number_Problems/A01_FInd_positive_and_negative_number.java) — Basic problem template
- [3_Array_problems/A01_count_odd_and_even.java](3_Array_problems/A01_count_odd_and_even.java) — Array processing pattern
- [10_Greedy_algorithm/p1_Assign_cookies.java](10_Greedy_algorithm/p1_Assign_cookies.java) — Full example with input/output
- [11_Binary_search_tree/p1_search_in_binary_tree.java](11_Binary_search_tree/p1_search_in_binary_tree.java) — Tree structure pattern

---

**Repository Intent**: Educational reference for DSA concepts. Prioritize clarity and algorithmic correctness over production-grade patterns.

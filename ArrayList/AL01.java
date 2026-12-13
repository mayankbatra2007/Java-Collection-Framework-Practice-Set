package ArrayList;

public class AL01 {
    
}
// What is ArrayList?
// ArrayList is a class in Java Collection Framework (JCF).
// It implements the List interface.
// It is a dynamic array, meaning its size can increase or decrease automatically.
// It belongs to the java.util package.

// import java.util.ArrayList;
// ArrayList<Integer> list = new ArrayList<>();

// Important Features
// 1. Dynamic size – automatically grows and shrinks.
// 2. Maintains insertion order.
// 3. Allows duplicate elements.
// 4. Allows null values.
// 5. Allows random access using index.
// 6. Not synchronized (not thread-safe).
// 7. Stores objects, not primitive data types (use wrapper classes).

// | Method | Description |
// |---|---|
// | `add()` | Adds an element |
// | `get(index)` | Returns element |
// | `set(index, value)` | Updates element |
// | `remove(index)` | Removes element by index |
// | `remove(value)` | Removes element by value |
// | `size()` | Returns number of elements |
// | `contains()` | Checks if element exists |
// | `isEmpty()` | Checks whether list is empty |
// | `clear()` | Removes all elements |
// | `indexOf()` | Returns first occurrence index |
// | `lastIndexOf()` | Returns last occurrence index |

// | Operation | Time Complexity |
// |---|---|
// | Access (`get`) | O(1) |
// | Add at end | O(1) amortized |
// | Add at index | O(n) |
// | Remove at index | O(n) |
// | Search (`contains`) | O(n) |
// | Update (`set`) | O(1) |

// Internal Working
// - ArrayList internally uses a dynamic array.
// - Default initial capacity is 10 when default storage is first allocated.
// - When the array becomes full, a larger array is created.
// - Existing elements are copied into the new array.
// - In Java's standard implementation, capacity typically grows by approximately 50%.
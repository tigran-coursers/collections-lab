# 1. Shopping list (ArrayList)

## Scenario
You plan your shopping. You add, change and remove products, and the order matters.

## Explore
[ArrayList visualizer](https://collections-visualizer.vercel.app/ArrayList/index.html)

1. `add(e)` 10, 20, 30.
2. `add(i,e)`: insert 15 at index 1. Watch the elements move right.
3. `remove(i)` at index 0. Watch the elements move left.
4. `set(i,e)` at index 1.
5. Add values until there are more than 10. Watch **Size** and **Capacity**.

**Size** is the number of elements. **Capacity** is the room in the internal array before it must grow.
Your Java code cannot ask an `ArrayList` for its capacity, and exact growth is an implementation detail.

## Predict
The list is `[10, 20, 30]`. You remove index 0. What is at index 1 now?

## Implement
In `ShoppingList`:
- `add`, `addAt`, `replace`, `removeAt`: check the name with `requireName` where there is a name. A bad index throws `IndexOutOfBoundsException`.
- `indexOf`: first match, or `-1`.
- `remove`: remove the first match only. Return `false` if there is none.

Duplicates are allowed. Names are case-sensitive.

## Example
`add("milk")`, `add("bread")`, `addAt(1, "eggs")` gives `[milk, eggs, bread]`.

## Done when
- [ ] `ShoppingListTest` passes.
- [ ] You can explain size and capacity.

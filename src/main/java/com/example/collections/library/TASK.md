# 9. Final challenge: library manager

## Scenario
A library has books, members and reservations. You choose the right collections.

## Explore
[All visualizers](https://collections-visualizer.vercel.app/). Use them to compare your choices.

1. **HashMap**: `put` keys 2 and 1, then `get` 2. Which structure finds a value by a key?
2. **HashSet**: `add(e)` 5 two times. Which one refuses duplicates?
3. **ArrayDeque**, **Queue** tab: `offer` 2, 1, then `poll`. Which one gives the oldest first?
4. **TreeMap**: `put` 3, 1, 2. Which one keeps keys sorted?

## Predict
Two books have the same title. What decides their order?

## Implement
All methods of `LibraryManager`. Add your own private fields. The method comments describe the behavior.
- Find a book by its id.
- Member ids are unique.
- Process reservations in arrival order. After processing, the member can reserve that book again.
- Show books sorted by title, then author, then id. Books with equal titles must all stay.

## Example
Add "Ocean Maps", then "Clock Towers". `booksSorted()` shows "Clock Towers" first.

## Done when
- [ ] `LibraryManagerTest` passes.
- [ ] You can give one reason for each collection you chose.

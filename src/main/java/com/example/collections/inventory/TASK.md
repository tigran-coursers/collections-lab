# 6. Product inventory (HashMap)

## Scenario
A shop stores products by a unique code. Staff find, update and remove them.

## Explore
[HashMap visualizer](https://collections-visualizer.vercel.app/HashMap/index.html). Keys must be whole numbers.

1. `put` key 1, value 10.
2. `put` key 17, value 20. Look at the bucket of both keys.
3. `get` 17.
4. `put` key 1, value 99. Does the size change?
5. `remove` 1, then `containsKey` 1.

A **collision** means two different keys use the same bucket. Different keys can even have the same
hash code (in Java, `"Aa"` and `"BB"` do). The map then uses `equals` to tell them apart.

## Predict
The map has key 1. You `put` key 1 again with a new value. How many entries are there?

## Implement
In `Inventory`:
- `add`: do not replace an existing code. Return `false`.
- `find`: `Optional.empty()` for an unknown code.
- `updateStock`: negative stock throws `IllegalArgumentException`; unknown code returns `false`.
- `remove`: unknown code returns `false`.

`Product` is immutable. Use `withStock`. Do not rely on iteration order.

## Example
Add `P-1` with stock 5. `updateStock("P-1", 8)` is `true`, and `find("P-1")` has stock 8.

## Done when
- [ ] `InventoryTest` passes.
- [ ] You can explain a collision.

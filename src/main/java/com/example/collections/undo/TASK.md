# 3. Undo history (stack with ArrayDeque)

## Scenario
A text editor remembers your actions. Undo removes the latest action first.

## Explore
[ArrayDeque visualizer](https://collections-visualizer.vercel.app/ArrayDeque/index.html), **Stack** tab.

1. `push` 1, 2, 3.
2. `peek`. Does the size change?
3. `pop` once.
4. `push` 4, then `pop` two times.

A stack is a behavior: last in, first out (LIFO). `Deque` is the interface, `ArrayDeque` is the class,
and a circular array is how it stores elements. The picture is a simplified model.

## Predict
`push A`, `push B`, `pop`, `push C`. In which order do the next two `pop` calls return?

## Implement
In `UndoHistory`: `save`, `latest`, `undo`.
- `save` rejects `null` or blank text with `IllegalArgumentException`.
- For an empty history, `latest` and `undo` return `Optional.empty()`.

## Example
`save("type")`, `save("bold")`. `undo()` returns `bold`, then `latest()` is `type`.

## Done when
- [ ] `UndoHistoryTest` passes.
- [ ] You can explain LIFO.

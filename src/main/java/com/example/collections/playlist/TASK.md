# 2. Music playlist (LinkedList)

## Scenario
Your music app adds songs at the start or the end of a playlist. It also removes songs from both ends.

## Explore
[LinkedList visualizer](https://collections-visualizer.vercel.app/LinkedList/index.html), **List** tab. More: [VisuAlgo linked list](https://visualgo.net/en/list), **DLL** tab.

1. `addLast` 10, then 20.
2. `addFirst` 5. Look at the `prev` and `next` links.
3. `add(i,e)`: insert 15 at index 2.
4. `get(i)` at index 2. Watch the walk from node to node.
5. `remove(i)` at index 0. Which node is first now?

Adding at an end is cheap. To reach a position, the list must first walk to it.
So a `LinkedList` insert in the middle is not always faster than an `ArrayList` insert.

## Predict
You call `addFirst` 1, `addFirst` 2, `addLast` 3. What is the order?

## Implement
In `Playlist`: `addFirst`, `addLast`, `removeFirst`, `removeLast`, `first`, `last`.
For an empty playlist the last four return `Optional.empty()`. The same song can appear twice.
`addFirst` and `addLast` reject `null` with `NullPointerException`.

## Example
`addLast(River)`, `addFirst(Sunrise)` gives `[Sunrise, River]`. `removeLast()` returns `River`.

## Done when
- [ ] `PlaylistTest` passes.
- [ ] You can explain why finding position 500 takes many steps.

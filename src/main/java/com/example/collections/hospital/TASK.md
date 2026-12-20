# 8. Waiting room (PriorityQueue)

This is a programming model with fictional data. It is not medical triage guidance.

## Scenario
The most urgent patient is next. With equal urgency, the patient who came first is next.

## Explore
[PriorityQueue visualizer](https://collections-visualizer.vercel.app/PriorityQueue/index.html), **Min-Heap**. More: [Binary heaps lesson](https://byte-sized-algorithms.vercel.app/#/binary-heaps/1).

1. **Add** 30, 10, 20, 5.
2. Compare the tree view and the array view.
3. **Peek**.
4. **Poll** two times. Watch the values move.

The smallest value is at the top, but the other values are **not** fully sorted.
Iterating or printing a `PriorityQueue` does not show removal order. Only `poll` gives that order.

## Predict
You add 30, 10, 20. Which values do three `poll` calls return?

## Implement
- `PatientOrder.compare`: urgency first, then arrival number.
- `WaitingRoom`: `arrive`, `next`, `treatNext`. An empty room gives `Optional.empty()`.

## Example
Alex (NORMAL), then Sam (CRITICAL), then Kim (CRITICAL). Order: Sam, Kim, Alex.

## Done when
- [ ] `WaitingRoomTest` passes.
- [ ] You can explain why a `PriorityQueue` is not a sorted list.

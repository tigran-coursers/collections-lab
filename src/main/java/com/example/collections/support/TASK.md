# 4. Support requests (queue with ArrayDeque)

## Scenario
A help desk receives requests. It answers the oldest request first.

## Explore
[ArrayDeque visualizer](https://collections-visualizer.vercel.app/ArrayDeque/index.html), **Queue** tab.

1. `offer` 1, 2, 3.
2. `peek`. Does the size change?
3. `poll` once.
4. `offer` 4, then `poll` until the queue is empty.

A queue is first in, first out (FIFO). `Queue` is the interface, `ArrayDeque` is the class.

## Predict
`offer A`, `offer B`, `poll`, `offer C`. What does `peek` show?

## Implement
In `SupportDesk`: `add` (use `offer`), `next` (use `peek`), `process` (use `poll`).
For an empty queue, `next` and `process` return `Optional.empty()`.

## Example
Add requests 1 and 2. `process()` returns request 1, then `next()` shows request 2.

## Done when
- [ ] `SupportDeskTest` passes.
- [ ] You can explain FIFO.

# 7. Appointment calendar (TreeMap)

## Scenario
A calendar stores appointments by date and time. It always shows them in time order.

## Explore
[TreeMap visualizer](https://collections-visualizer.vercel.app/TreeMap/index.html). Keys must be whole numbers.

1. `put` keys 10, 20, 30 (any text value). Watch the tree change shape and color.
2. `put` 5 and 25. Read the sorted view under the tree.
3. `ceilingKey` 21, then `floorKey` 21.
4. `firstKey` and `lastKey`.
5. `remove` 20.

`TreeMap` keeps keys sorted with a red-black tree. You use it; you do not write the balancing.

## Predict
The keys are 10, 20, 30. What is `ceilingKey(20)`?

## Implement
In `AppointmentCalendar`:
- `add`: one appointment per time. Keep the first one and return `false`.
- `all`: earliest first.
- `nextAtOrAfter`: an exact time counts.
- `between`: `from` included, `to` excluded. `from` after `to` throws `IllegalArgumentException`.

## Example
Appointments at 09:00 and 11:00. `nextAtOrAfter(10:00)` is the 11:00 one. `between(09:00, 11:00)` has only 09:00.

## Done when
- [ ] `AppointmentCalendarTest` passes.
- [ ] You can explain "included" and "excluded".

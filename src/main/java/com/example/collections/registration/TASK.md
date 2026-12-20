# 5. Event registration (HashSet)

## Scenario
People register for an event with an email. One email can register only once.

## Explore
[HashSet visualizer](https://collections-visualizer.vercel.app/HashSet/index.html)

1. `add(e)` 1, 2, 3.
2. `add(e)` 2 again. What happens to the size?
3. `contains(e)` 3, then 9.
4. `remove(e)` 1.
5. Turn on **Collision Demo Mode** and add more values.

## Predict
You add `5`, `5`, `7`. What is the size?

## Implement
Part A, in `EventRegistration`: `register`, `isRegistered`, `cancel`.
Call `Emails.normalize` on every email. It gives lower case without outer spaces, and throws
`IllegalArgumentException` for an invalid email. Do not rely on iteration order.

Part B, in `Ticket`: `equals` and `hashCode`.
Two tickets are equal when `eventCode` and `seat` are equal. The holder does not matter.
Equal objects must have equal hash codes.

## Example
`register("ana@example.com")` is `true`. `register(" ANA@example.com ")` is `false`.

## Done when
- [ ] `EventRegistrationTest` and `TicketTest` pass.
- [ ] You can explain why a `HashSet` needs both methods.
